package Adapter

import model.Card

import scala.collection.mutable.ArrayBuffer

trait CardSource {
  def loadCards(): ArrayBuffer[Card]
}
