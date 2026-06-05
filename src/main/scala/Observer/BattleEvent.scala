package Observer

class BattleEvent(
                   private val eventMessage: String,
                   private val eventDamage: Int
                 ) {
  def message: String =
    eventMessage

  def damage: Int =
    eventDamage

  def hasDamage: Boolean =
    eventDamage > 0

  
}
