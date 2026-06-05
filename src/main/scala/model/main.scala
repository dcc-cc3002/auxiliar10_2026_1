package model

import Adapter.{CardSource, LegacyCardApi, LegacyCardApiAdapter}
import Observer.{AchievementObserver, ConsoleObserver, GameEvents}
import Proxy.BattleRulesProxy

@main def runCardTraining(): Unit =
  val cardSource: CardSource =
    new LegacyCardApiAdapter(new LegacyCardApi)

  val events = new GameEvents

  events.attach(new ConsoleObserver)
  events.attach(new AchievementObserver)

  val realBattle = new TrainingBattle(
    cardSource.loadCards(),
    new TrainingDummy("Training Dummy", 20),
    events
  )

  val battle: BattleActions =
    new BattleRulesProxy(realBattle)

  battle.showHand()

  battle.playCard(1)
  battle.playCard(0)
  battle.playCard(1)

  battle.showHand()

  battle.playCard(0)