package com.oniroo.game.team

import org.bukkit.Bukkit
import org.bukkit.entity.Player
import java.util.*

class Team {
    //TODO: 팀 구조 통합 관리
}

object TeamRegistry {
    //TODO: 추가, 삭제 -> 등록 기능
}

object MinecraftTeam {
    //TODO: 인게임 서버 차원 팀 관리
}

object DiscordTeam {
    //TODO: 디스코드 팀 관리
}

object DiscordTeamUI {
    //TODO: 디스코드 팀 UX
}

object MinecraftTeamUI {
    //TODO: 인게임 팀 Player UX(?)
}

object TeamData {
    //TODO: 데이터 JSON? YML? 로 저장
}

data class TeamConfig(
    val name: String,
    val members: MutableList<Member>
)

class Member(
    val name: String,
    val uuid: UUID
) {
    val player = Bukkit.getPlayer(uuid)
}

object PlayerRegistry {
    val players = mutableListOf<Player>()

    fun registerPlayer(player: Player) = players.add(player)
}