package Adapter

import model.Card

trait CardSource {
  def loadCards(): List[Card]
}
