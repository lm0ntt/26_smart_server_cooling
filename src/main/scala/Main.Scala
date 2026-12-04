@main def runCoolingTest(): Unit =
  val cooling = new CoolingSystem()

  println(cooling.process(CoolingEvent.HeatImpulse(-5)))
  println(cooling.process(CoolingEvent.CompressorCooling(0, 2)))
  println(cooling.process(CoolingEvent.FreeCooling(3)))
  println(cooling.currentState)