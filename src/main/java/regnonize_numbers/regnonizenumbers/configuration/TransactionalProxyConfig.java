package regnonize_numbers.regnonizenumbers.configuration;

import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.annotation.EnableTransactionManagement;
@Configuration
@EnableTransactionManagement(proxyTargetClass = true)
@EnableAspectJAutoProxy(proxyTargetClass = true)
public class TransactionalProxyConfig {
    //here we are resolved lazy initialization of transactional 
    //this can added when we are have a lot of relantions beetween entities one inside the another.
    // and we need to do one query to get all data.(this is not good practice for entity graphs.)
    //Cause in entity grapsh we use Set instead of List and we have a lot of relations between entities, we can get LazyInitializationException when we try to access the data outside of the transaction.
}
