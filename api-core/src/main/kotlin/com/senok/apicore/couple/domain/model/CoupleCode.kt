package com.senok.apicore.couple.domain.model

import com.senok.apicore.common.domain.DomainModel
import com.senok.corecommon.constants.CoupleConstant
import java.time.LocalDateTime
import java.util.*

class CoupleCode(
    val coupleId: Long,
    val code: String,
    val expiredAt: LocalDateTime,
): DomainModel<CoupleCode>() {
    
    companion object {
        fun generateCode(
            coupleId: Long
        ): CoupleCode {

            return CoupleCode(
                coupleId,
                UUID.randomUUID().toString(),
                LocalDateTime.now().plusDays(CoupleConstant.expiredDay)
            )
        }
    }
}