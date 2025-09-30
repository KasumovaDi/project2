package com.example.kyrsach

import android.content.ContentValues
import android.content.Context
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.Assert.*
import org.junit.Before


@RunWith(AndroidJUnit4::class)
class DbHelperTest
{

    private lateinit var dbHelper: DbHelper
    private lateinit var context: Context

    @Before
    fun setUp()
    {
        context = ApplicationProvider.getApplicationContext()
        dbHelper = DbHelper(context, null)
    }

    @Test
    fun testAddUser()
    {
        val user = User(
            login = "testUser",
            pass = "testPass",
            email = "test@example.com",
            name = "Test",
            secondName = "User",
            lastName = "Last"
        )
        dbHelper.addUser(user)

        val cursor = dbHelper.readableDatabase.rawQuery("SELECT * FROM users WHERE login = ?", arrayOf("testUser"))
        assertTrue(cursor.moveToFirst())
        cursor.close()
    }

    @Test
    fun testUpdateUser()
    {
        val user = User(
            login = "testUser",
            pass = "testPass",
            email = "test@example.com",
            name = "Test",
            secondName = "User",
            lastName = "Last"
        )
        dbHelper.addUser(user)
        val userId = dbHelper.getUser(user.login, user.pass)
        assertTrue(userId)

        dbHelper.updateUser(1, "NewName", "NewSecondName", "NewLastName")

        val updatedUser = dbHelper.getUserById(1)
        assert(updatedUser != null)
        assertEquals("NewName", updatedUser?.name)
        assertEquals("NewSecondName", updatedUser?.secondName)
        assertEquals("NewLastName", updatedUser?.lastName)
    }

    @Test
    fun testAddOrganizations()
    {
        val organizations = listOf(
            Organization(
                id = 1,
                title = "Org1",
                description = "Description1",
                image = "Image1",
                website = "Website1",
                category = "Category1",
                favorite = false,
                accountNumber = "Account1",
                bankName = "Bank1",
                swiftCode = "Swift1"
            )
        )
        dbHelper.addOrganizations(organizations)

        val cursor = dbHelper.readableDatabase.rawQuery("SELECT * FROM organizations WHERE id = ?", arrayOf("1"))
        assertTrue(cursor.moveToFirst())
        cursor.close()
    }

    @Test
    fun testAddFavorite()
    {
        val user = User(
            login = "testUser",
            pass = "testPass",
            email = "test@example.com",
            name = "Test",
            secondName = "User",
            lastName = "Last"
        )
        dbHelper.addUser(user)

        val userId = dbHelper.getUser(user.login, user.pass)
        assertTrue(userId)

        val organization = Organization(
            id = 1,
            title = "Org1",
            description = "Description1",
            image = "Image1",
            website = "Website1",
            category = "Category1",
            favorite = false,
            accountNumber = "Account1",
            bankName = "Bank1",
            swiftCode = "Swift1"
        )
        dbHelper.addOrganizations(listOf(organization))

        val result = dbHelper.addFavorite(1, 1)
        assertTrue(result)
        val isFavorite = dbHelper.isFavorite(1)
        assertTrue(isFavorite)
    }

    @Test
    fun testDeleteFavorite()
    {
        val user = User(
            login = "testUser",
            pass = "testPass",
            email = "test@example.com",
            name = "Test",
            secondName = "User",
            lastName = "Last"
        )
        dbHelper.addUser(user)

        val userId = dbHelper.getUser(user.login, user.pass)
        assertTrue(userId)

        val organization = Organization(
            id = 1,
            title = "Org1",
            description = "Description1",
            image = "Image1",
            website = "Website1",
            category = "Category1",
            favorite = false,
            accountNumber = "Account1",
            bankName = "Bank1",
            swiftCode = "Swift1"
        )

        dbHelper.addOrganizations(listOf(organization))
        dbHelper.addFavorite(1, 1)
        dbHelper.deleteFavorite(1)

        val isFavorite = dbHelper.isFavorite(1)
        assertFalse(isFavorite)
    }

    @Test
    fun testDeleteAccount()
    {
        val user = User(
            login = "testUser",
            pass = "testPass",
            email = "test@example.com",
            name = "Test",
            secondName = "User",
            lastName = "Last"
        )
        dbHelper.addUser(user)

        val userId = dbHelper.getUser(user.login, user.pass)
        assertTrue(userId)
        val result = dbHelper.deleteAccount(1)
        assertTrue(result)
        val cursor = dbHelper.readableDatabase.rawQuery("SELECT * FROM users WHERE id = ?", arrayOf("1"))
        assertFalse(cursor.moveToFirst())
        cursor.close()
    }

    @Test
    fun testGetUser()
    {
        val user = User(
            login = "testUser",
            pass = "testPass",
            email = "test@example.com",
            name = "Test",
            secondName = "User",
            lastName = "Last"
        )
        dbHelper.addUser(user)

        val result = dbHelper.getUser(user.login, user.pass)
        assertTrue(result)
    }

    @Test
    fun testGetUserById()
    {
        val userId = 1
        val expectedUser = User(
            login = "testUser",
            pass = "testPass",
            email = "test@example.com",
            name = "Test",
            secondName = "User",
            lastName = "Last"
        )

        val values = ContentValues().apply {
            put("id", userId)
            put("login", expectedUser.login)
            put("pass", expectedUser.pass)
            put("email", expectedUser.email)
            put("name", expectedUser.name)
            put("secondName", expectedUser.secondName)
            put("lastName", expectedUser.lastName)
        }
        dbHelper.writableDatabase.insert("users", null, values)

        val actualUser = dbHelper.getUserById(userId)

        assertEquals(expectedUser.login, actualUser?.login)
        assertEquals(expectedUser.pass, actualUser?.pass)
        assertEquals(expectedUser.email, actualUser?.email)
        assertEquals(expectedUser.name, actualUser?.name)
        assertEquals(expectedUser.secondName, actualUser?.secondName)
        assertEquals(expectedUser.lastName, actualUser?.lastName)
    }


    @Test
    fun testGetFavoriteOrganizations()
    {
        val organization1 = ContentValues().apply {
            put("id", 1)
            put("title", "Org1")
            put("description", "Description1")
            put("image", "Image1")
            put("website", "www.org1.com")
            put("category", "Category1")
            put("accountNumber", "123456789")
            put("bankName", "Bank1")
            put("swiftCode", "SWIFT1")
        }
        dbHelper.writableDatabase.insert("organizations", null, organization1)

        val favorite1 = ContentValues().apply {
            put("id", 1)
            put("user_id", 1)
        }
        dbHelper.writableDatabase.insert("favorite_organizations", null, favorite1)
        Storage.getInstance().userId = 1

        val favorites = dbHelper.getFavoriteOrganizations()
        assertEquals(1, favorites.size)
        val favoriteOrg1 = favorites.first { it.id == 1 }

        assertEquals("Org1", favoriteOrg1.title)
        assertEquals("Description1", favoriteOrg1.description)
        assertEquals("Image1", favoriteOrg1.image)
        assertEquals("www.org1.com", favoriteOrg1.website)
        assertEquals("Category1", favoriteOrg1.category)
        assertEquals("123456789", favoriteOrg1.accountNumber)
        assertEquals("Bank1", favoriteOrg1.bankName)
        assertEquals("SWIFT1", favoriteOrg1.swiftCode)

        dbHelper.close()
    }
}