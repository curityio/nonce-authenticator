/*
 * Copyright 2025 Curity AB
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package io.curity.identityserver.plugin.nonce.descriptor;

import io.curity.identityserver.plugin.nonce.anonymous.JwtValidator;
import io.curity.identityserver.plugin.nonce.anonymous.NonceAuthenticatorAnonymousRequestHandler;
import io.curity.identityserver.plugin.nonce.authentication.NonceAuthenticatorAuthenticationRequestHandler;
import io.curity.identityserver.plugin.nonce.authentication.templates.NonceRepresentationFunction;
import io.curity.identityserver.plugin.nonce.config.NonceAuthenticatorPluginConfig;
import se.curity.identityserver.sdk.Nullable;
import se.curity.identityserver.sdk.authentication.AnonymousRequestHandler;
import se.curity.identityserver.sdk.authentication.AuthenticatorRequestHandler;
import se.curity.identityserver.sdk.haapi.RepresentationFunction;
import se.curity.identityserver.sdk.plugin.ManagedObject;
import se.curity.identityserver.sdk.plugin.descriptor.AuthenticatorPluginDescriptor;
import se.curity.identityserver.sdk.web.RequestHandlerSet;

import java.util.Map;
import java.util.Optional;

import static java.util.Collections.singletonMap;
import static java.util.Collections.unmodifiableMap;

public final class NonceAuthenticatorPluginDescriptor implements AuthenticatorPluginDescriptor<NonceAuthenticatorPluginConfig>
{
    @Override
    public String getPluginImplementationType()
    {
        return "nonce";
    }

    @Override
    public Class<? extends NonceAuthenticatorPluginConfig> getConfigurationType()
    {
        return NonceAuthenticatorPluginConfig.class;
    }

    @Override
    public Map<String, Class<? extends AuthenticatorRequestHandler<?>>> getAuthenticationRequestHandlerTypes()
    {
        return unmodifiableMap(singletonMap("index", NonceAuthenticatorAuthenticationRequestHandler.class));
    }

    @Override
    public Map<String, Class<? extends AnonymousRequestHandler<?>>> getAnonymousRequestHandlerTypes()
    {
        return unmodifiableMap(singletonMap("index", NonceAuthenticatorAnonymousRequestHandler.class));
    }

    @Override
    public Optional<? extends ManagedObject<NonceAuthenticatorPluginConfig>> createManagedObject(NonceAuthenticatorPluginConfig configuration)
    {
        return Optional.of(new JwtValidator(configuration));
    }

    @Override
    public @Nullable Map<String, Class<? extends RepresentationFunction>> getRepresentationFunctions()
    {
        return unmodifiableMap(singletonMap("authenticate/get", NonceRepresentationFunction.class));
    }

    /**
     * The anonymous endpoint is called directly by an application. The authentication endpoint is only posted to by
     * the page of this authenticator, or by an API client, whose requests are never cross-site, so it is not listed.
     */
    @Override
    public RequestHandlerSet allowedHandlersForCrossSiteNonSafeRequests()
    {
        return RequestHandlerSet.of(NonceAuthenticatorAnonymousRequestHandler.class);
    }
}
