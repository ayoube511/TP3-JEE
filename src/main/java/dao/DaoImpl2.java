// dao/DaoImpl2.java (150.0, profil dev)
package dao;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

// Exemple: rendre DaoImpl2 prioritaire
// dao/DaoImpl2.java
@Profile("dev")
@Component("dao2")
public class DaoImpl2 implements IDao {
    @Override public double getValue(){ return 150.0; }
}

