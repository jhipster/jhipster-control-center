package tech.jhipster.controlcenter.config;

import static org.assertj.core.api.Assertions.assertThat;

import com.nimbusds.openid.connect.sdk.op.OIDCProviderMetadata;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import net.minidev.json.JSONObject;
import org.junit.jupiter.api.Test;

/**
 * Regression test for https://github.com/jhipster/jhipster-control-center/issues/174
 *
 * Keycloak advertises an {@code mtls_endpoint_aliases} object in its OIDC
 * discovery document. Older Nimbus OIDC SDK versions fail to parse that
 * nested object, which prevents the application from starting.
 */
class OidcProviderMetadataParseTest {

    @Test
    void shouldParseKeycloakMetadataWithMtlsEndpointAliases() throws Exception {
        // Spring Security first deserializes the discovery document into a
        // Map (nested objects become LinkedHashMap) and then passes that map
        // to Nimbus. Reproduce that exact path instead of parsing raw JSON.
        Map<String, Object> aliases = new LinkedHashMap<>();
        aliases.put("token_endpoint", "https://keycloak:9443/auth/realms/jhipster/protocol/openid-connect/token");

        Map<String, Object> metadataMap = new LinkedHashMap<>();
        metadataMap.put("issuer", "http://keycloak:9080/auth/realms/jhipster");
        metadataMap.put(
            "authorization_endpoint",
            "http://keycloak:9080/auth/realms/jhipster/protocol/openid-connect/auth"
        );
        metadataMap.put("token_endpoint", "http://keycloak:9080/auth/realms/jhipster/protocol/openid-connect/token");
        metadataMap.put("jwks_uri", "http://keycloak:9080/auth/realms/jhipster/protocol/openid-connect/certs");
        metadataMap.put("response_types_supported", Collections.singletonList("code"));
        metadataMap.put("subject_types_supported", Collections.singletonList("public"));
        metadataMap.put("id_token_signing_alg_values_supported", Collections.singletonList("RS256"));
        metadataMap.put("mtls_endpoint_aliases", aliases);

        OIDCProviderMetadata parsed = OIDCProviderMetadata.parse(new JSONObject(metadataMap));

        assertThat(parsed.getIssuer().getValue()).isEqualTo("http://keycloak:9080/auth/realms/jhipster");
        assertThat(parsed.getTokenEndpointURI().toString())
            .isEqualTo("http://keycloak:9080/auth/realms/jhipster/protocol/openid-connect/token");
    }
}
