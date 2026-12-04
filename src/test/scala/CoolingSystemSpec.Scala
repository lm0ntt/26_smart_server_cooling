import org.scalatest.funsuite.AnyFunSuite

class CoolingSystemSpec extends AnyFunSuite:

  test("heat impulse increases temperature"):
    val system = new CoolingSystem()
    system.process(CoolingEvent.HeatImpulse(5))
    assert(system.currentState.temperature == 25.0)

  test("compressor cooling increases energy consumption"):
    val system = new CoolingSystem()
    system.process(CoolingEvent.CompressorCooling(3, 1.5))
    assert(system.currentState.temperature == 17.0)
    assert(system.currentState.totalEnergyKWh == 1.5)

  test("invalid event is rejected"):
    val system = new CoolingSystem()
    assert(system.process(CoolingEvent.HeatImpulse(-2)).isLeft)

  test("free cooling does not consume energy"):
    val system = new CoolingSystem()
    system.process(CoolingEvent.FreeCooling(4))
    assert(system.currentState.temperature == 16.0)
    assert(system.currentState.totalEnergyKWh == 0.0)

  test("door opening increases temperature"):
    val system = new CoolingSystem()
    system.process(CoolingEvent.DoorOpened(3))
    assert(system.currentState.temperature == 23.0)

  test("complete cooling scenario calculates correct results"):
    val system = new CoolingSystem()

    system.process(CoolingEvent.HeatImpulse(4))
    system.process(CoolingEvent.DoorOpened(3))
    system.process(CoolingEvent.CompressorCooling(5, 2.0))
    system.process(CoolingEvent.FreeCooling(2))

    assert(system.currentState.temperature == 20.0)
    assert(system.currentState.totalEnergyKWh == 2.0)
    assert(system.currentState.maxTemperature == 27.0)
    assert(system.currentState.alerts.nonEmpty)