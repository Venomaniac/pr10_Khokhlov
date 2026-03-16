abstract class BaseCable {
    abstract val type: String
    abstract val cores: Int
    abstract val diameter: Double
    abstract fun getQuality(): Double
    abstract fun getInfo(): String
}