package tech.jhipster.controlcenter.security.oauth2;

import static org.assertj.core.api.Assertions.assertThat;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.nimbusds.openid.connect.sdk.op.OIDCProviderMetadata;
import java.util.Map;
import net.minidev.json.JSONObject;
import org.junit.jupiter.api.Test;

/**
 * Regression test for parsing a Keycloak 15 and later discovery document.
 */
class OidcDiscoveryParsingTest {

    @Test
    void parseKeycloakDiscoveryDocumentWithMtlsEndpointAliases() throws Exception {
        String discoveryDocument =
            "{\"issuer\":\"http://localhost:9080/auth/realms/jhipster\"," +
            "\"authorization_endpoint\":\"http://localhost:9080/auth/realms/jhipster/protocol/openid-connect/auth\"," +
            "\"token_endpoint\":\"http://localhost:9080/auth/realms/jhipster/protocol/openid-connect/token\"," +
            "\"jwks_uri\":\"http://localhost:9080/auth/realms/jhipster/protocol/openid-connect/certs\"," +
            "\"response_types_supported\":[\"code\"]," +
            "\"subject_types_supported\":[\"public\"]," +
            "\"id_token_signing_alg_values_supported\":[\"RS256\"]," +
            "\"mtls_endpoint_aliases\":{" +
                "\"token_endpoint\":\"https://localhost:9443/auth/realms/jhipster/protocol/openid-connect/token\"," +
                "\"revocation_endpoint\":\"https://localhost:9443/auth/realms/jhipster/protocol/openid-connect/revoke\"}}";

        Map<String, Object> configuration = new ObjectMapper().readValue(discoveryDocument, new TypeReference<Map<String, Object>>() {});

        OIDCProviderMetadata metadata = OIDCProviderMetadata.parse(new JSONObject(configuration));

        assertThat(metadata.getIssuer()).isNotNull();
        assertThat(metadata.getTokenEndpointURI()).isNotNull();
    }
}
