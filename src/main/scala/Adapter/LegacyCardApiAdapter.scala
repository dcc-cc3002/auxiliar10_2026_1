package Adapter
import model.Card

import scala.collection.mutable.ArrayBuffer
class LegacyCardApiAdapter(private val api: LegacyCardApi) extends CardSource{

  def loadCards(): ArrayBuffer[Card] =
    ArrayBuffer.from(api.getCards().map(parseCard))
    
  private def parseCard(raw: String): Card =
    val parts = raw.split(";")
    val name = parts(0)
    val damage = parts(1).toInt

    new Card(name, damage)
}