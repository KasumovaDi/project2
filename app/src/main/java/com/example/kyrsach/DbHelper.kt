package com.example.kyrsach

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteConstraintException
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import android.util.Log

class DbHelper(val context: Context, val factory: SQLiteDatabase.CursorFactory?) :
    SQLiteOpenHelper(context, "app", factory, 15)
{
    override fun onCreate(db: SQLiteDatabase?)
    {
        val userQuery = "CREATE TABLE IF NOT EXISTS users(id INTEGER PRIMARY KEY, login TEXT, pass TEXT, email TEXT, name TEXT, secondName TEXT, lastName TEXT)"
        db?.execSQL(userQuery)
        val orgQuery = "CREATE TABLE IF NOT EXISTS organizations (id INTEGER PRIMARY KEY, title TEXT, description TEXT, image TEXT, " +
                    "website TEXT, category TEXT, accountNumber TEXT, bankName TEXT, swiftCode TEXT)"
        db?.execSQL(orgQuery)
        val favOrgQuery = "CREATE TABLE IF NOT EXISTS favorite_organizations (id INTEGER PRIMARY KEY, user_id INTEGER, FOREIGN KEY(user_id) REFERENCES users(id))"
        db?.execSQL(favOrgQuery)
    }

    override fun onUpgrade(db: SQLiteDatabase?, oldVersion: Int, newVersion: Int)
    {
        db?.execSQL("DROP TABLE IF EXISTS users")
        db?.execSQL("DROP TABLE IF EXISTS organizations")
        db?.execSQL("DROP TABLE IF EXISTS favorite_organizations")
        onCreate(db)
    }

    fun addUser(user: User)
    {
        val values = ContentValues().apply {
            put("login", user.login)
            put("pass", user.pass)
            put("email", user.email)
            put("name", user.name)
            put("secondName", user.secondName)
            put("lastName", user.lastName)
        }

        val db = this.writableDatabase
        try
        {
            val userId = db.insert("users", null, values)
            Storage.getInstance().userId = userId.toInt()
        }
        catch (e: Exception)
        {
            Log.e("DbHelper", "Error while adding user: ${e.message}")
        }
        finally
        {
            db.close()
        }
    }

    fun updateUser(userId: Int, name: String, secondName: String, lastName: String)
    {
        val db = this.writableDatabase
        val values = ContentValues().apply {
            put("name", name)
            put("secondName", secondName)
            put("lastName", lastName)
        }
        db.update("users", values, "id = ?", arrayOf(userId.toString()))
        db.close()
    }

    fun addOrganizations(organizations: List<Organization>)
    {
        val db = this.writableDatabase
        db.beginTransaction()
        try
        {
            organizations.forEach { organization ->
                val values = ContentValues().apply {
                    put("id", organization.id)
                    put("title", organization.title)
                    put("description", organization.description)
                    put("image", organization.image)
                    put("website", organization.website)
                    put("category", organization.category)
                }
                db.insert("organizations", null, values)
            }
            db.setTransactionSuccessful()
        }
        finally
        {
            db.endTransaction()
            db.close()
        }
    }

    fun userReg(login: String): Boolean
    {
        val db = this.readableDatabase
        val cursor = db.rawQuery("SELECT id FROM users WHERE login = ?", arrayOf(login))

        cursor.close()
        db.close()
        return false
    }

    fun addFavorite(userId: Int, orgId: Int): Boolean
    {
        val db = this.writableDatabase
        return try
        {
            val cursor = db.rawQuery("SELECT 1 FROM favorite_organizations WHERE id = ?", arrayOf(orgId.toString()))
            val exists = cursor.moveToFirst()
            cursor.close()

            if (!exists)
            {
                val values = ContentValues().apply {
                    put("id", orgId)
                    put("user_id", userId)
                }
                db.insert("favorite_organizations", null, values)
            }
            else
            {
                Log.w("DbHelper", "Организация с id=$orgId уже добавлена в избранное")
            }
            true
        }
        catch (e: SQLiteConstraintException)
        {
            Log.e("DbHelper", "Не удалось добавить организацию в избранное", e)
            false
        }
        finally
        {
            db.close()
        }
    }

    fun deleteFavorite(orgId: Int)
    {
        val userId = Storage.getInstance().userId
        if (userId != null)
        {
            val db = this.writableDatabase
            val rowsDeleted = db.delete("favorite_organizations", "id = ? AND user_id = ?", arrayOf(orgId.toString(), userId.toString()))
            if (rowsDeleted == 0)
            {
                Log.e("DbHelper", "Не удалось удалить организацию из избранного")
            }
            db.close()
        }
    }

    fun deleteAccount(userId: Int): Boolean
    {
        val db = this.writableDatabase
        return try
        {
            val rowsDeleted = db.delete("users", "id = ?", arrayOf(userId.toString()))
            rowsDeleted > 0
        }
        catch (e: Exception)
        {
            e.printStackTrace()
            false
        }
    }

    fun getUser(login: String, pass: String): Boolean
    {
        val db = this.readableDatabase
        val result =
            db.rawQuery("SELECT id FROM users WHERE login = ? AND pass = ?", arrayOf(login, pass))

        if (result.moveToFirst())
        {
            val userId = result.getInt(0)
            Storage.getInstance().userId = userId
            result.close()
            return true
        }
        result.close()
        return false
    }

    fun getUserById(userId: Int): User?
    {
        val db = this.readableDatabase
        val cursor = db.rawQuery("SELECT login, pass, email, name, secondName, lastName FROM users WHERE id = ?", arrayOf(userId.toString()))

        var user: User? = null
        if (cursor.moveToFirst())
        {
            user = User(
                login = cursor.getString(cursor.getColumnIndexOrThrow("login")) ?: "",
                pass = cursor.getString(cursor.getColumnIndexOrThrow("pass")) ?: "",
                email = cursor.getString(cursor.getColumnIndexOrThrow("email")) ?: "",
                name = cursor.getString(cursor.getColumnIndexOrThrow("name")) ?: "",
                secondName = cursor.getString(cursor.getColumnIndexOrThrow("secondName")) ?: "",
                lastName = cursor.getString(cursor.getColumnIndexOrThrow("lastName")) ?: ""
            )
        }
        cursor.close()
        db.close()
        return user
    }

    fun getFavoriteOrganizations(): List<Organization>
    {
        val favorites = mutableListOf<Organization>()
        try
        {
            val db = this.readableDatabase
            val currentUserId = Storage.getInstance().userId

            val cursor = db.rawQuery("SELECT * FROM organizations INNER JOIN favorite_organizations " +
                        "ON organizations.id = favorite_organizations.id " +
                        "WHERE favorite_organizations.user_id = ?", arrayOf(currentUserId.toString())
            )
            if (cursor.moveToFirst())
            {
                do
                {
                    val org = Organization(
                        id = cursor.getInt(cursor.getColumnIndexOrThrow("id")),
                        title = cursor.getString(cursor.getColumnIndexOrThrow("title")),
                        description = cursor.getString(cursor.getColumnIndexOrThrow("description")),
                        image = cursor.getString(cursor.getColumnIndexOrThrow("image")),
                        website = cursor.getString(cursor.getColumnIndexOrThrow("website")),
                        category = cursor.getString(cursor.getColumnIndexOrThrow("category")),
                        favorite = true,
                        accountNumber = cursor.getString(cursor.getColumnIndexOrThrow("accountNumber")),
                        bankName = cursor.getString(cursor.getColumnIndexOrThrow("bankName")),
                        swiftCode = cursor.getString(cursor.getColumnIndexOrThrow("swiftCode"))
                    )
                    favorites.add(org)
                }
                while (cursor.moveToNext())
            }
            cursor.close()
            db.close()
        }
        catch (error: Exception)
        {
            Log.d("DbHelper", "Favorites count: ${favorites.size}")
        }
        return favorites
    }

    fun isFavorite(orgId: Int): Boolean
    {
        val userId = Storage.getInstance().userId
        val db = this.readableDatabase
        val cursor = db.rawQuery("SELECT * FROM favorite_organizations WHERE id = ? AND user_id = ?", arrayOf(orgId.toString(), userId.toString()))

        val isFavorite = cursor.moveToFirst()
        cursor.close()
        db.close()
        Log.d("DbHelper", "Adding favorite: orgId=$orgId, userId=${Storage.getInstance().userId}")
        return isFavorite
    }
}
