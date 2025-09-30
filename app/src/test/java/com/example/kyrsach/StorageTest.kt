package com.example.kyrsach

import org.junit.Test
import org.junit.Assert.*
import org.junit.Before

class StorageTest
{
    private lateinit var storage: IStorage

    @Before
    fun setUp()
    {
        storage = Storage.getInstance()
    }

    @Test
    fun testSetAndGetUserId()
    {
        val testUserId = 123

        storage.userId = testUserId
        val result = storage.userId

        assertEquals(testUserId, result)
    }

    @Test
    fun testSetAndGetOrgId()
    {
        val testOrgId = 456

        storage.orgId = testOrgId
        val result = storage.orgId

        assertEquals(testOrgId, result)
    }

    @Test
    fun testSetAndGetUserLogin()
    {
        val testUserLogin = "test_login"

        storage.userLogin = testUserLogin
        val result = storage.userLogin

        assertEquals(testUserLogin, result)
    }

    @Test
    fun testSetAndGetUserPassword()
    {
        val testUserPassword = "test_password"

        storage.userPassword = testUserPassword
        val result = storage.userPassword

        assertEquals(testUserPassword, result)
    }

    @Test
    fun testSetAndGetUserEmail()
    {
        val testUserEmail = "test@example.com"

        storage.userEmail = testUserEmail
        val result = storage.userEmail

        assertEquals(testUserEmail, result)
    }
}