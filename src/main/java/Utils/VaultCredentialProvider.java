package Utils;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

public class VaultCredentialProvider {

	private static final HttpClient HTTP_CLIENT = HttpClient.newHttpClient();
	private static final Gson GSON = new Gson();
	private final String SERVICE_URL = "https://cp.cyberark.internal.das/AIMWebService/api/Accounts";
	private final Properties properties;
	private final String file = "config.properties";

	private static final long EXPIRATION_TIME = TimeUnit.MINUTES.toMillis(10);
	private static final ConcurrentHashMap<String, CacheEntry> cache = new ConcurrentHashMap<>();

	public VaultCredentialProvider() {
		properties = new Properties();
		loadProperties();
	}

	private boolean isExpired(CacheEntry entry) {
		return System.currentTimeMillis() - entry.timestamp > EXPIRATION_TIME;
	}

	public UserCredential fetchCredential(String environment) {

		CacheEntry cachedEntry = cache.get(environment);

		if (cachedEntry != null && !isExpired(cachedEntry)) {
			return cachedEntry.userCredential;
		}

		String appId = getCredValue(environment, "appId");
		String safeId = getCredValue(environment, "safe");
		String object = getCredValue(environment, "object");
		String serviceName = getCredValue(environment, "serviceName");
		try {
			UserCredential userCredential = fetchCredentialsFromCCP(appId, safeId, object);
			userCredential.setServiceName(serviceName);

			if (userCredential != null) {
				cache.put(environment, new CacheEntry(userCredential, System.currentTimeMillis()));
			}
			return userCredential;
		} catch (Exception e) {
			System.out.print("Error while calling CCPS  " + e);
		}
		return null;
	}

	private String getCredValue(String env, String key) {

		String value = properties.getProperty(env + ".vault.credential." + key);

		if (value == null) {
			value = properties.getProperty("vault.credential." + key, "NOT_FOUND");
		}

		return value;
	}

	private void loadProperties() {

		InputStream reader = null;
		try {

			reader = getClass().getClassLoader().getResourceAsStream(file);
			if (reader != null) {
				properties.load(reader);
			} else {
				throw new FileNotFoundException("PropFile not found");
			}

		} catch (Exception e) {
			System.out.println("\n Exception in prop file ! " + e);
		} finally {
			try {
				reader.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
		}

	}

	private UserCredential fetchCredentialsFromCCP(String appId, String safeId, String object) throws Exception {
		String url = String.format("%s?AppID=%s&Safe=%s&Object=%s", SERVICE_URL, appId, safeId, object);
		System.out.println("Fetching credentials from: " + url);

		HttpRequest request = HttpRequest.newBuilder().uri(URI.create(url)).GET().build();

		HttpResponse<String> response = HTTP_CLIENT.send(request, HttpResponse.BodyHandlers.ofString());
		Map<String, Object> map = GSON.fromJson(response.body(), new TypeToken<Map<String, Object>>() {
		}.getType());
		return new UserCredential((String) map.get("UserName"), (String) map.get("Content"));
	}

	/*
	 * public static void main(String[] args) { VaultCredentialProvider
	 * credentialProvider = new VaultCredentialProvider();
	 * System.out.print(credentialProvider.fetchCredential("qa"));
	 * 
	 * }
	 */

	private static class CacheEntry {
		private final UserCredential userCredential;
		private final long timestamp;

		public CacheEntry(UserCredential userCredential, long timestamp) {
			this.userCredential = userCredential;
			this.timestamp = timestamp;
		}
	}
}
