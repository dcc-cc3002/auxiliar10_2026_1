package Observer

class AchievementObserver extends Observer {
  private var totalDamage: Int = 0
  private var announcedTenDamage: Boolean = false
  private var announcedTwentyDamage: Boolean = false

  override def update(event: BattleEvent): Unit =
    if event.hasDamage then
      totalDamage = totalDamage + event.damage

      if totalDamage >= 10 && !announcedTenDamage then
        println("[ACHIEVEMENT] Apprentice attacker: 10 total damage!")
        announcedTenDamage = true

      if totalDamage >= 20 && !announcedTwentyDamage then
        println("[ACHIEVEMENT] Dummy destroyer: 20 total damage!")
        announcedTwentyDamage = true
}