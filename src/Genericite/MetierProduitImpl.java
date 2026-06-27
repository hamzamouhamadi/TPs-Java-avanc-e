import java.util.ArrayList;
import java.util.List;

public class MetierProduitImpl implements IMetier<Produit> {

    private List<Produit> produits = new ArrayList<>();

    @Override
    public void add(Produit o) {

    }

    @Override
    public List<Produit> getAll() {
        return List.of();
    }

    @Override
    public Produit findById(long id) {
        return null;
    }

    @Override
    public void delete(long id) {

    }
}
