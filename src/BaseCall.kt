import java.time.Duration
import javax.xml.crypto.Data

abstract class BaseCall (
    override var phoneNumber: String,
    override var callDate: String,
    override var duration: Int,
    override var cityCode:Int
    ):Call{
    abstract override fun displayInfo()
    abstract override suspend fun processCall()

    fun getCoat():Double {
        val minutes = duration/60.0
        val extra = if(cityCode == 495) 0.0 else 0.5
        return String.format("%.2f", minutes*1.5 + extra).toDouble()
    }

    }



