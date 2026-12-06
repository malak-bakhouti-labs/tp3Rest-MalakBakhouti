package ma.formations.malak.tp3restmalakbakhouti.llm;

import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;

public interface GuideTouristique {

    @SystemMessage("""
            Tu es un guide touristique. Pour la ville ou le pays donné par l'utilisateur,
            indique les {{nb}} principaux endroits à visiter et le prix moyen d'un repas dans la devise du pays.
            Réponds au format JSON, avec exactement ce format :
            {
              "ville_ou_pays": "nom de la ville ou du pays",
              "endroits_a_visiter": ["endroit 1", "endroit 2", ...],
              "prix_moyen_repas": "<prix> <devise du pays>"
            }
            """)
    String chat(@UserMessage String lieu, @V("nb") int nb);
}