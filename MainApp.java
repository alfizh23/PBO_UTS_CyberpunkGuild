public class MainApp {

    public static void main(String[] args) {

        // ===============================
        // UPCASTING ke array Agent[]
        // ===============================
        Agent[] guild = {
            new Hacker("ZeroX", 100),
            new Cyborg("Titan-9", 150)
        };

        System.out.println("=== ULTIMATE SKILL ACTIVATED ===");

        // Polymorphism
        for (Agent agent : guild) {

            // Memanggil method override
            agent.ultimateSkill();

            // ===================================
            // Cek apakah object implement Hackable
            // ===================================
            if (agent instanceof Hackable) {

                // Downcasting
                Hackable hacker = (Hackable) agent;

                // Memanggil method interface
                hacker.bypassFirewall();
            }

            System.out.println();
        }

        System.out.println("=== SIMULASI DAMAGE ===");

        try {

            // Menyerang agent sampai HP minus
            guild[0].setHp(-50);

        } catch (DeadAgentException e) {

            // Menangkap custom exception
            System.out.println("ERROR: " + e.getMessage());
        }

        System.out.println("\nProgram selesai tanpa crash.");
    }
}