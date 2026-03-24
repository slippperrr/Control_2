interface Call {
    var phoneNumber:String
    var callDate:String
    var duration: Int
    var cityCode: Int

    fun displayInfo()
    suspend fun processCall()
}