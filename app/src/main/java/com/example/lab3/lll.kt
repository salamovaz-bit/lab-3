package com.example.lab3

class MyTask {
    //  Задание 1 — Датчик с основным конструктором
    class Sensor(val id: String, var reading: Double) {
        init {
            require(id.isNotBlank()) { "Sensor id must not be blank" }
            require(reading.isFinite()) { "Initial reading must be finite" }
        }

        fun update(reading: Double) {
            require(reading.isFinite()) { "Reading must be a finite number" }
            this.reading = reading
        }

        override fun toString(): String = "Sensor(id=$id, reading=$reading)"
    }

    fun demoTask1() {
        println("=== Задание 1 ===")
        val s1 = Sensor("TMP-01", 21.5)
        val s2 = Sensor("HUM-02", 45.0)
        s1.update(23.8)
        println(s1)
        println(s2)
        // Пример проверки крайнего случая:
        // Sensor("   ", 10.0) // бросит IllegalArgumentException
    }

    //  Задание 2 — Инкапсулированный счетчик
    class Counter(private val start: Int = 0) {
        private var current: Int = start

        fun value(): Int = current

        fun inc(step: Int = 1) {
            require(step > 0) { "Step must be positive, got $step" }
            current += step
        }

        fun reset() {
            current = start
        }
    }

    fun demoTask2() {
        println("\n=== Задание 2 ===")
        val c = Counter()
        println("Initial: ${c.value()}")
        c.inc()
        println("After inc(): ${c.value()}")
        c.inc(2)
        println("After inc(2): ${c.value()}")
        c.reset()
        println("After reset(): ${c.value()}")
    }

    //  Задание 3 — Иерархия транспортных средств
    open class Vehicle(val brand: String) {
        init {
            require(brand.isNotBlank()) { "Brand must not be blank" }
        }

        open fun info(): String = "Vehicle $brand"
        open fun maxSpeedKmh(): Int = 0
    }

    class Car(brand: String, val doors: Int) : Vehicle(brand) {
        init {
            require(doors >= 2) { "Car must have at least 2 doors, got $doors" }
        }

        override fun info(): String = "Car $brand, doors=$doors"
        override fun maxSpeedKmh(): Int = 180
    }

    class Bike(brand: String, val gears: Int) : Vehicle(brand) {
        init {
            require(gears >= 1) { "Bike must have at least 1 gear, got $gears" }
        }

        override fun info(): String = "Bike $brand, gears=$gears"
        override fun maxSpeedKmh(): Int = 45
    }

    fun demoTask3() {
        println("\n=== Задание 3 ===")
        val car = Car("Toyota", 4)
        val bike = Bike("Trek", 18)
        println("${car.info()} | maxSpeed=${car.maxSpeedKmh()} km/h")
        println("${bike.info()} | maxSpeed=${bike.maxSpeedKmh()} km/h")
    }

    //  Задание 4 — Расчет заработной платы (super)
    open class Employee(val name: String, val baseSalary: Int) {
        init {
            require(name.isNotBlank()) { "Name must not be blank" }
            require(baseSalary >= 0) { "Base salary must be non-negative" }
        }

        open fun pay(): Int = baseSalary
        open fun describe(): String = "$name: ${pay()}"
    }

    class Accountant(name: String, baseSalary: Int, val bonusPercent: Int) : Employee(name, baseSalary) {
        init {
            require(bonusPercent in 0..100) { "Bonus percent must be in 0..100, got $bonusPercent" }
        }

        override fun pay(): Int {
            val base = super.pay()
            return base + (base * bonusPercent) / 100
        }

        override fun describe(): String = "Accountant ${super.describe()}"
    }

    class Intern(name: String, baseSalary: Int, val mentor: String) : Employee(name, baseSalary) {
        init {
            require(mentor.isNotBlank()) { "Mentor name must not be blank" }
        }

        override fun pay(): Int = super.pay() / 2
    }

    fun demoTask4() {
        println("\n=== Задание 4 ===")
        val staff: List<Employee> = listOf(
            Employee("Alex", 1000),
            Accountant("Maria", 1200, 15),
            Intern("Tim", 800, "Alex")
        )
        var totalPay = 0
        for (emp in staff) {
            println(emp.describe())
            totalPay += emp.pay()
        }
        println("Total payroll: $totalPay")
    }

    //  Задание 5 — Полиморфные затраты на доставку
    open class Parcel(val id: String, val weightKg: Double) {
        init {
            require(id.isNotBlank()) { "Parcel id must not be blank" }
            require(weightKg.isFinite() && weightKg > 0.0) { "Weight must be positive and finite" }
        }

        open fun shippingCost(): Double = weightKg * 2.0
    }

    class ExpressParcel(id: String, weightKg: Double) : Parcel(id, weightKg) {
        override fun shippingCost(): Double = super.shippingCost() + 15.0
    }

    class EconomyParcel(id: String, weightKg: Double) : Parcel(id, weightKg) {
        override fun shippingCost(): Double = super.shippingCost() * 0.8
    }

    fun totalShipping(parcels: List<Parcel>): Double = parcels.sumOf { it.shippingCost() }

    fun demoTask5() {
        println("\n=== Задание 5 ===")
        val parcels: List<Parcel> = listOf(
            Parcel("P-1", 5.0),
            ExpressParcel("P-2", 3.0),
            EconomyParcel("P-3", 10.0)
        )
        println("Total shipping: %.2f".format(totalShipping(parcels)))
    }

    //  Задание 6 — Каталог Upcast
    fun printFleet(fleet: List<Vehicle>) {
        for (v in fleet) {
            println(v.info())
        }
    }

    fun demoTask6() {
        println("\n=== Задание 6 ===")
        val v: Vehicle = Car("Volvo", 4)
        println("Upcast info: ${v.info()}")

        val fleet: List<Vehicle> = listOf(
            Car("Volvo", 4),
            Bike("Trek", 18)
        )
        printFleet(fleet)
    }

    //  Задание 7 — Smart cast и безопасный downcast
    fun doorsOrZero(v: Vehicle): Int {
        if (v is Car) {
            return v.doors
        }
        return 0
    }

    fun demoTask7() {
        println("\n=== Задание 7 ===")
        println("Car doors: ${doorsOrZero(Car("Audi", 4))}")
        println("Bike doors: ${doorsOrZero(Bike("Giant", 21))}")

        val c = (Bike("X", 3) as? Car)
        println("Safe cast result: ${c ?: "null (not a Car)"}")

        // Небезопасное приведение типов (вызовет ClassCastException):
        // val badCast = Bike("X", 3) as Car
    }

    //  Задание 8 — Иерархия градуированной оценки
    open class Assessment(val title: String, val maxPoints: Int) {
        init {
            require(title.isNotBlank()) { "Title must not be blank" }
            require(maxPoints > 0) { "maxPoints must be > 0" }
        }

        open fun scoreTowardGrade(raw: Int): Double =
            (raw.coerceIn(0, maxPoints)).toDouble() / maxPoints
    }

    class Quiz(title: String, maxPoints: Int, val penaltyIfLate: Double) : Assessment(title, maxPoints) {
        init {
            require(penaltyIfLate in 0.0..0.5) { "penaltyIfLate must be in 0.0..0.5" }
        }

        // Применяем базовое отношение из super и уменьшаем на штраф за опоздание
        override fun scoreTowardGrade(raw: Int): Double =
            super.scoreTowardGrade(raw) * (1.0 - penaltyIfLate)
    }

    class Project(title: String, maxPoints: Int, val bonusCap: Double) : Assessment(title, maxPoints) {
        init {
            require(bonusCap >= 0.0 && bonusCap.isFinite()) { "bonusCap must be non-negative and finite" }
        }

        // Для raw <= maxPoints используем super, а при превышении разрешаем бонус до 1.0 + bonusCap
        override fun scoreTowardGrade(raw: Int): Double {
            if (raw <= maxPoints) {
                return super.scoreTowardGrade(raw)
            }
            val capped = raw.toDouble().coerceAtMost(maxPoints * (1.0 + bonusCap))
            return capped / maxPoints
        }
    }

    fun demoTask8() {
        println("\n=== Задание 8 ===")
        val assessments: List<Assessment> = listOf(
            Assessment("Homework 1", 100),
            Quiz("Quiz 1", 20, 0.2),
            Project("Final Project", 100, 0.15)
        )
        val rawScores = listOf(85, 18, 120)
        for (i in assessments.indices) {
            val a = assessments[i]
            val raw = rawScores[i]
            println("${a.title} (raw=$raw): %.3f".format(a.scoreTowardGrade(raw)))
        }
    }
    // Задание 9 — Каналы уведомлений (видимость)
    open class Notification(private val payload: String) {
        init {
            require(payload.isNotBlank()) { "Payload must not be blank" }
        }

        protected fun body(): String = payload
        open fun render(): String = body()
    }

    class EmailNotification(payload: String, val to: String) : Notification(payload) {
        init {
            require(to.isNotBlank()) { "Recipient email must not be blank" }
        }

        override fun render(): String = "[Email to $to]: ${body()}"
    }

    class SmsNotification(payload: String, val phone: String) : Notification(payload) {
        init {
            require(phone.isNotBlank()) { "Phone must not be blank" }
        }

        override fun render(): String = "[SMS to $phone]: ${body()}"
    }

    fun sendAll(items: List<Notification>) {
        for (item in items) {
            println(item.render())
        }
    }

    fun demoTask9() {
        println("\n=== Задание 9 ===")
        val notifications: List<Notification> = listOf(
            Notification("Plain alert"),
            EmailNotification("Welcome aboard!", "user@example.com"),
            SmsNotification("Your code is 4821", "+996555123456")
        )
        sendAll(notifications)
    }

    //  Задание 10 — Продажа билетов в зоопарке
    open class Ticket(val code: String, val basePrice: Int) {
        init {
            require(code.isNotBlank()) { "Ticket code must not be blank" }
            require(basePrice >= 0) { "Base price must be non-negative" }
        }

        open fun price(): Int = basePrice
    }

    class AdultTicket(code: String, basePrice: Int) : Ticket(code, basePrice)

    class ChildTicket(code: String, basePrice: Int, val guardianCode: String) : Ticket(code, basePrice) {
        init {
            require(guardianCode.isNotBlank()) { "Guardian code must not be blank" }
        }

        override fun price(): Int = super.price() / 2
    }

    class VipTicket(code: String, basePrice: Int, val loungeAccess: Boolean) : Ticket(code, basePrice) {
        override fun price(): Int = super.price() + if (loungeAccess) 50 else 20
    }

    fun checkout(tickets: List<Ticket>): Int = tickets.sumOf { it.price() }

    fun childGuardianCodes(tickets: List<Ticket>): List<String> {
        val result = mutableListOf<String>()
        for (t in tickets) {
            if (t is ChildTicket) {
                result.add(t.guardianCode)
            }
        }
        return result
    }

    fun demoTask10() {
        println("\n=== Задание 10 ===")
        val tickets: List<Ticket> = listOf(
            AdultTicket("A-1", 60),
            ChildTicket("C-1", 60, "G-1"),
            VipTicket("V-1", 60, loungeAccess = true),
            ChildTicket("C-2", 60, "G-9")
        )
        println("total=${checkout(tickets)}")
        println("guardians=${childGuardianCodes(tickets).joinToString(", ")}")
    }

    //  Точка входа
    fun main() {
        demoTask1()
        demoTask2()
        demoTask3()
        demoTask4()
        demoTask5()
        demoTask6()
        demoTask7()
        demoTask8()
        demoTask9()
        demoTask10()
    }
    }
}