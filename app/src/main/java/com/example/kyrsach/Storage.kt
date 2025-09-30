package com.example.kyrsach

interface IStorage
{
    var userLogin: String?
    var userPassword: String?
    var userEmail: String?
    var userId: Int?
    var orgId: Int?
}

open class Storage private constructor(): IStorage
{
    override var userId: Int? = null
    override var orgId: Int? = null
    override var userLogin: String? = null
    override var userPassword: String? = null
    override var userEmail: String? = null

    companion object
    {
        private var instance : IStorage? = null

        fun  getInstance(): IStorage
        {
            if (instance == null)
                instance = Storage()
            return instance!!
        }
    }
}