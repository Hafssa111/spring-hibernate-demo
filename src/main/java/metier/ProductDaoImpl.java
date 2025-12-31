package metier;package metier;

















































}    }                             .list();                             .createQuery("from Product", Product.class)        return sessionFactory.getCurrentSession()    public List<Product> findAll() {    @Override    }        return sessionFactory.getCurrentSession().get(Product.class, id);    public Product findById(int id) {    @Override    }        return true;        sessionFactory.getCurrentSession().update(product);    public boolean update(Product product) {    @Override    }        return true;        sessionFactory.getCurrentSession().delete(product);    public boolean delete(Product product) {    @Override    }        return true;        session.save(product);        Session session = sessionFactory.getCurrentSession();    public boolean create(Product product) {    @Override    private SessionFactory sessionFactory;    @Autowiredpublic class ProductDaoImpl implements IDao<Product> {@Transactional@Repositoryimport java.util.List;import org.springframework.transaction.annotation.Transactional;import org.springframework.stereotype.Repository;import org.springframework.beans.factory.annotation.Autowired;import org.hibernate.SessionFactory;import org.hibernate.Session;import entities.Product;import dao.IDao;
import dao.IDao;
import entities.Product;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
@Transactional
public class ProductDaoImpl implements IDao<Product> {

    @Autowired
    private SessionFactory sessionFactory;

    @Override
    public boolean create(Product product) {
        Session session = sessionFactory.getCurrentSession();
        session.save(product);
        return true;
    }

    @Override
    public boolean delete(Product product) {
        sessionFactory.getCurrentSession().delete(product);
        return true;
    }

    @Override
    public boolean update(Product product) {
        sessionFactory.getCurrentSession().update(product);
        return true;
    }

    @Override
    public Product findById(int id) {
        return sessionFactory.getCurrentSession().get(Product.class, id);
    }

    @Override
    public List<Product> findAll() {
        return sessionFactory.getCurrentSession()
                             .createQuery("from Product", Product.class)
                             .list();
    }
}