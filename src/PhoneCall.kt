import kotlinx.coroutines.delay
import java.time.Duration
import java.util.*

class PhoneCall (
    phoneNumber: String,
    callDate: String,
    duration: Int,
    cityCode:Int
        ):BaseCall(phoneNumber,callDate,duration,cityCode)
{
    override fun displayInfo() {
        println("Телефонный звонок")
        println("Номер: $phoneNumber")
        println("Дата разговора: $callDate")
        println("Длительность разговора: $duration")
        println("Код города: $cityCode")
        println("Стоимость: ${getCoat()} руб")
        println("НДС(20%): ${String.format("%.2f",getCoat()*0.20)} руб")
        println("Итого: ${nalog()} руб")
        println("----------------------------")
    }

    override suspend fun processCall() {
        println("Обработка звонка на $phoneNumber ...")
        delay(1000)
        println("Звонок на $phoneNumber обработан")
        println("Стоимость: ${getCoat()} руб | НДС: ${nalog()} руб")

    }

    fun nalog():Double{
        val cost = getCoat()
        val tax = 0.20
        return String.format("%.2f",cost * (1+tax)).toDouble()
    }
}