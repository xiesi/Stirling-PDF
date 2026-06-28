package com.example.cluttermanager.data.repository

import com.example.cluttermanager.data.local.FamilyMemberDao
import com.example.cluttermanager.data.model.FamilyMember
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FamilyMemberRepository @Inject constructor(
    private val familyMemberDao: FamilyMemberDao
) {
    fun getAllMembers(): Flow<List<FamilyMember>> = familyMemberDao.getAllMembers()

    suspend fun getMemberById(id: Long): FamilyMember? = familyMemberDao.getMemberById(id)

    suspend fun insert(member: FamilyMember): Long = familyMemberDao.insert(member)

    suspend fun update(member: FamilyMember) = familyMemberDao.update(member)

    suspend fun delete(member: FamilyMember) = familyMemberDao.delete(member)
}
