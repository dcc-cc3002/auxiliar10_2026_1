package Observer

class ConsoleObserver extends Observer {
  override def update(event: BattleEvent): Unit =
    println(s"[EVENT] ${event.message}")
}