package Observer

import scala.collection.mutable.ArrayBuffer

class GameEvents extends Subject {
  private val observers : ArrayBuffer[Observer] = ArrayBuffer()

  override def attach(observer: Observer): Unit =
    observers += observer

  override def detach(observer: Observer): Unit =
    observers -= observer

  override def notifyObservers(event: BattleEvent): Unit =
    observers.foreach(observer => observer.update(event))
}