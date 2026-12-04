
enum CoolingEvent:
  case HeatImpulse(degrees: Double)
  case CompressorCooling(degrees: Double, energyKWh: Double)
  case DoorOpened(degrees: Double)
  case FreeCooling(degrees: Double)

case class CoolingState(
                         temperature: Double = 20.0,
                         totalEnergyKWh: Double = 0.0,
                         maxTemperature: Double = 20.0,
                         alerts: List[String] = Nil
                       )

class CoolingSystem(
                     initialTemperature: Double = 20.0,
                     temperatureLimit: Double = 25.0
                   ):
  private var state = CoolingState(
    temperature = initialTemperature,
    maxTemperature = initialTemperature
  )

  def currentState: CoolingState = state

  def process(event: CoolingEvent): Either[String, CoolingState] =
    val result = event match
      case CoolingEvent.HeatImpulse(degrees) if degrees > 0 =>
        Right(state.temperature + degrees -> state.totalEnergyKWh)

      case CoolingEvent.DoorOpened(degrees) if degrees > 0 =>
        Right(state.temperature + degrees -> state.totalEnergyKWh)

      case CoolingEvent.CompressorCooling(degrees, energy)
        if degrees > 0 && energy > 0 =>
        Right(state.temperature - degrees -> (state.totalEnergyKWh + energy))

      case CoolingEvent.FreeCooling(degrees) if degrees > 0 =>
        Right(state.temperature - degrees -> state.totalEnergyKWh)

      case _ =>
        Left("Invalid event parameters")

    result.map { case (newTemperature, newEnergy) =>
      val newMax = math.max(state.maxTemperature, newTemperature)

      val newAlerts =
        if newTemperature > temperatureLimit then
          state.alerts :+ s"Temperature exceeded $temperatureLimit C"
        else state.alerts

      state = CoolingState(
        temperature = newTemperature,
        totalEnergyKWh = newEnergy,
        maxTemperature = newMax,
        alerts = newAlerts
      )

      state
    }
