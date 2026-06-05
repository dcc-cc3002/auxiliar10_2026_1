package Observer

trait Observer {
  def update(event: BattleEvent): Unit
}