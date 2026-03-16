class ShieldCable(type: String,
                  cores: Int,
                  diameter: Double,
                  val hasShield: Boolean) : Cable(type, cores, diameter) {
    override fun getQuality(): Double {
        val q = super.getQuality()
        return if (hasShield) 2.0 * q else 0.7 * q
    }
    override fun getInfo(): String {
        val shield = if (hasShield) "с оплеткой" else "без оплетки"
        return "Кабель: $type ($shield) | Жил: $cores | Диаметр: ${"%.2f".format(diameter)}мм | Qp = ${"%.2f".format(getQuality())}"
    }
}