package util;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;
/**
 * Without volatile, the JVM is allowed to do this:

Thread A:
1. Allocate memory for MongodbConnector
2. Assign reference to `connector`   ← visible to other threads
3. Run constructor (initialize fields)

Thread B:
4. Sees `connector != null`
5. Uses object whose fields are not initialized yet
 */
public class MongodbConnector {

	//The direction of the mongo database server
	private final static String URL = "mongodb://localhost:27017";
	//The name of the database
	private final static String DBNAME = "testdb";
	//Singleton object
	private static volatile MongodbConnector connector;
	//Este objeto representa un cliente para la conmunicación con el servidor de mongodb
	private static MongoClient client;
	//This object represents a database in the mongo server obtained through the client
	private static MongoDatabase database;
	
	
	
	// 1. Configurar el proveedor de POJOs para que sea automático
//	static CodecRegistry pojoCodecRegistry = CodecRegistries.fromRegistries(
//	    MongoClientSettings.getDefaultCodecRegistry(),
//	    CodecRegistries.fromProviders(PojoCodecProvider.builder().automatic(true).build())
//	);

	//Alternative Thread safe solutions
//	private static final MongodbConnector INSTANCE = new MongodbConnector();
//	static {
//	    try {
//	        INSTANCE = new MongodbConnector();
//	    } catch (Exception e) {
//	        throw new ExceptionInInitializerError(e);
//	    }
//	}
	
	/**
	 * Constructor: donde realizamos el proceso de inicialización de la 
	 * clase para crear objetos específicos
	 */
	private MongodbConnector() {
		//connector = this;
//		try {
//			Thread.sleep(1000);
//		} catch (InterruptedException e) {
//			e.printStackTrace();
//		}
		client = MongoClients.create(URL);
		database = client.getDatabase(DBNAME);//.withCodecRegistry(pojoCodecRegistry);
		
	}
	//The first version: not safe without synchronization
//	public static MongodbConnector getInstance() {
//		if(connector == null) {
//			connector = new MongodbConnector();
//		}
//		return connector;
//	}
	private static Object lock = new Object();
	//The second version: safe with synchronization but we should 
	//reduce as much as possible the synchronized area
//	public static synchronized MongodbConnector getInstance() {
//		if (connector == null) {
//			connector = new MongodbConnector();
//		}
//		return connector;
//	}
	public static MongodbConnector getInstance() {
		//If "connector" object is null, we create an instance of this class
		//otherwise, we return the object that has been created already
		if(connector == null) {
			synchronized (lock) {
				if(connector == null) {
					/**
					 * This looks atomic, but it’s actually:
					 * Allocate memory
					 * Assign reference
					 * Run constructor
					 */
					connector = new MongodbConnector();
				}
			}
		}
		return connector;
	}
	
	public MongoDatabase getDatabase() {
		return database;
	}
	
	public MongoDatabase getDatabase(String dbName) {
		return client.getDatabase(dbName);
	}
	
	public static void main(String[] args) {
		
		
		/**
		 * "MongoClients" es la clase usada para crear objetos de cliente para 
		 * acceder al servidor
		 * "MongoClient" es la clase para acceder al servidor de base de datos
		 */
		MongoClient client = MongoClients.create(URL);
		MongoDatabase database = client.getDatabase(DBNAME);
		System.out.println(client);
		System.out.println(database);
		
	}
	
}
