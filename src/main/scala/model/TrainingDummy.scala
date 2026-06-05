package model

class TrainingDummy(
                     private val dummyName: String,
                     private var currentHp: Int
                   ){
  def name: String =
    dummyName

  def hp: Int =
    currentHp

  def receiveDamage(amount: Int): Unit =
    currentHp = math.max(0, currentHp - amount)

  def isDefeated: Boolean =
    currentHp <= 0
}
