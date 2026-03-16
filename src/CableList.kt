class CableList : Info {
    private val cables = mutableListOf<Info>()

    fun add(cable: Info) {
        cables.add(cable)
    }
    override fun getInfo(): String {
        if (cables.isEmpty()) return "Список пуст"

        var result = "\n=== СПИСОК КАБЕЛЕЙ ===\n"
        for (i in cables.indices) {
            result += "${i + 1}. ${cables[i].getInfo()}\n"
        }
        return result
    }
    override fun getQuality(): Double {
        return if (cables.isEmpty()) 0.0
        else cables.sumOf { it.getQuality() } / cables.size
    }
}