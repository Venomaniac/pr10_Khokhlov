open class Cable(override val type: String,
            override val cores: Int,
            override val diameter: Double): BaseCable(), Info {
    constructor() : this("Обычный", 2, 1.0)
    constructor(type: String, cores: Int) : this(type, cores, 1.0)
    override fun getQuality(): Double {
        return diameter / cores
    }
    override fun getInfo(): String {
        return "Кабель: $type | Жил: $cores | Диаметр: ${"%.2f".format(diameter)}мм | Q = ${"%.2f".format(getQuality())}"
    }
}