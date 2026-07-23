/*
 * Copyright (C) 2024 Dremio
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package org.projectnessie.server.authn;

import io.quarkus.security.AuthenticationFailedException;
import io.quarkus.security.identity.IdentityProvider;
import io.quarkus.security.identity.IdentityProviderManager;
import io.quarkus.security.identity.SecurityIdentity;
import io.quarkus.security.identity.request.AuthenticationRequest;
import io.quarkus.vertx.http.runtime.security.ChallengeData;
import io.quarkus.vertx.http.runtime.security.HttpAuthenticationMechanism;
import io.quarkus.vertx.http.runtime.security.HttpCredentialTransport;
import io.smallrye.mutiny.Uni;
import io.smallrye.mutiny.groups.UniCreate;
import io.vertx.ext.web.RoutingContext;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import org.projectnessie.quarkus.config.QuarkusNessieAuthenticationConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * HTTP authentication mechanism implementation to disallow all unauthorized accesses, except for
 * the explicitly configured paths and static resources.
 */
@ApplicationScoped
public class NessieAuthMechanism implements HttpAuthenticationMechanism {

    private static final Logger LOGGER = LoggerFactory.getLogger(NessieAuthMechanism.class);

    /**
     * {@code HttpAuthenticationMechanism}s with a higher priority are "asked" first, let
     * `NessieAuthMechanism` be called quite late, basically as the last one.
     */
    public static final int PRIORITY = 0;

    private final boolean enabled;

    private final AuthenticationFailedException unauthorized;

    private final Set<String> anonymousPaths;

    private final Set<String> anonymousPathPrefixes;

    @Inject
    public NessieAuthMechanism(QuarkusNessieAuthenticationConfig config) {
        this.enabled = config.enabled();
        this.unauthorized = new AuthenticationFailedException("Missing or unrecognized credentials");
        Set<String> paths = new HashSet<>();
        config.anonymousPaths().ifPresent(paths::addAll);
        config.anonymousPathPrefixes().ifPresent(paths::addAll);
        this.anonymousPaths = paths;
        this.anonymousPathPrefixes = config.anonymousPathPrefixes().map(prefixes -> prefixes.stream().map(p -> p + '/').collect(Collectors.toSet())).orElse(Set.of());
    }

    boolean checkPath(String path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getPriority() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Uni<SecurityIdentity> authenticate(RoutingContext context, IdentityProviderManager identityProviderManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * See Quarkus implementation of {@code
     * io.quarkus.vertx.http.runtime.security.HttpAuthenticator.NoAuthenticationMechanism.authenticate(RoutingContext,
     * IdentityProviderManager)}.
     */
    private Uni<SecurityIdentity> anonymous() {
        return Uni.createFrom().optional(Optional.empty());
    }

    @Override
    public Uni<ChallengeData> getChallenge(RoutingContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Uni<HttpCredentialTransport> getCredentialTransport(RoutingContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
