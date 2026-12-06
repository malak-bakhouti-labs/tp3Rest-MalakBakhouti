package ma.formations.malak.tp3restmalakbakhouti.resource;

import jakarta.inject.Inject;
import jakarta.ws.rs.DefaultValue;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import ma.formations.malak.tp3restmalakbakhouti.llm.LlmClient;

@Path("/guide")
public class GuideTouristiqueResource {

    @Inject
    private LlmClient llmClient;

    /**
     * Donne les principaux endroits à visiter dans une ville ou un pays.
     *
     * @param villeOuPays le nom de la ville ou du pays.
     * @param nb le nombre d'endroits à visiter (2 par défaut).
     * @return un document JSON avec les endroits à visiter et le prix moyen d'un repas.
     */
    @GET
    @Path("lieu/{ville_ou_pays}")
    @Produces(MediaType.APPLICATION_JSON)
    public String endroitsDeVisite(@PathParam("ville_ou_pays") String villeOuPays,
                                   @QueryParam("nb") @DefaultValue("2") int nb) {
        return llmClient.envoyerQuestion(villeOuPays, nb);
    }
}