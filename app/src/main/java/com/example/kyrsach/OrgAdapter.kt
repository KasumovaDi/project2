package com.example.kyrsach

import android.content.Context
import android.content.Intent
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class orgAdapter(var org: List<Organization>, var context: Context) : RecyclerView.Adapter<orgAdapter.MyViewHolder>()
{
    private val dbHelper = DbHelper(context, null)
    var orgList: List<Organization> = org
    var filteredOrgList: List<Organization> = orgList

    class MyViewHolder(view: View) : RecyclerView.ViewHolder(view)
    {
        val image: ImageView = view.findViewById(R.id.image_list_org)
        val title: TextView = view.findViewById(R.id.text_list_title)
        val btn: Button = view.findViewById(R.id.botton_list_org)
        val favoriteButton: ImageView = view.findViewById(R.id.favorite_button)

    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder
    {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.org_in_list, parent, false)
        return MyViewHolder(view)
    }

    override fun getItemCount(): Int
    {
        return filteredOrgList.size
    }

    fun updateData(newList: List<Organization>)
    {
        orgList = newList
        filteredOrgList = newList
        notifyDataSetChanged()
    }

    override fun onBindViewHolder(holder: MyViewHolder, position: Int)
    {
        val organization = filteredOrgList[position]

        holder.title.text = organization.title
        val imageId = context.resources.getIdentifier(organization.image, "drawable", context.packageName)
        holder.image.setImageResource(imageId)

        holder.btn.setOnClickListener {
            val intent = Intent(context, orgItem::class.java)
            intent.putExtra("org_title", organization.title)
            intent.putExtra("description_org", organization.description)
            intent.putExtra("social_link", organization.website)
            intent.putExtra("image_org", organization.image)
            intent.putExtra("account_number", organization.accountNumber)
            intent.putExtra("bank_name", organization.bankName)
            intent.putExtra("swift_code", organization.swiftCode)
            context.startActivity(intent)
        }

        holder.favoriteButton.setImageResource(
            if (organization.favorite) R.drawable.favorite_red else R.drawable.favorite_white
        )

        val userId = Storage.getInstance().userId
        if (userId == null)
        {
            Log.e("Akkaynt", "User ID is null.")
            return
        }

        holder.favoriteButton.setOnClickListener {
            if (organization.favorite)
            {
                dbHelper.deleteFavorite(organization.id)
            }
            else
            {
                 dbHelper.addFavorite(userId, organization.id)
            }
            organization.favorite = !organization.favorite
            notifyItemChanged(position)
        }
    }

    fun filterCategory(category: String)
    {
        filteredOrgList = if (category == "All")
        {
            orgList
        }
        else
        {
            orgList.filter { it.category.contains(category, ignoreCase = true) }
        }
        notifyDataSetChanged()
    }

    fun filter(query: String)
    {
        filteredOrgList = orgList.filter { it.title.contains(query, ignoreCase = true) }
        notifyDataSetChanged()
    }
}




