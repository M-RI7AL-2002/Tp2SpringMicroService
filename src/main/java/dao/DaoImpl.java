package dao;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component("dao")  // Déclare cette classe comme un bean Spring avec l'identifiant "dao"
@Profile("prod")
public class DaoImpl implements IDao {

    @Override
    public double getValue() {
        return 150;
    }
}
