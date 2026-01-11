package com.oniroo.notiflow.core.message

import com.oniroo.notiflow.dsl.NotiflowDSL
import net.kyori.adventure.text.format.NamedTextColor as C
import org.bukkit.Sound as S

@NotiflowDSL
enum class MessageTypes(
    val defaultMessage: String,
    val color: C,
    val defaultSound: S? = null
) {
    PASS("성공했습니다", C.GREEN, S.ENTITY_PLAYER_LEVELUP),
    FAIL("실패했습니다", C.RED, S.ENTITY_VILLAGER_NO),
    ERROR("문제가 발생하였습니다", C.RED, S.BLOCK_ANVIL_LAND);
}