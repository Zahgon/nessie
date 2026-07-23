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
package org.projectnessie.nessie.networktools;

// Code mostly copied from io.netty.resolver.dns.ResolvConf, but with the addition to extract
// the 'search' option values.
//
// Marker for Nessie LICENSE file - keep it
// CODE_COPIED_TO_NESSIE
import static java.util.Collections.unmodifiableList;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Looks up the {@code nameserver}s and {@code search} domains from the {@code /etc/resolv.conf}
 * file, intended for Linux and macOS.
 */
public final class ResolvConf {

    private final List<InetSocketAddress> nameservers;

    private final List<String> searchList;

    public static ResolvConf fromReader(BufferedReader reader) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ResolvConf fromFile(String file) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ResolvConf system() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private ResolvConf(BufferedReader reader) throws IOException {
        List<InetSocketAddress> nameservers = new ArrayList<>();
        List<String> searchList = new ArrayList<>();
        String ln;
        while ((ln = reader.readLine()) != null) {
            ln = ln.trim();
            if (ln.isEmpty()) {
                continue;
            }
            if (ln.startsWith("nameserver")) {
                ln = ln.substring("nameserver".length()).trim();
                nameservers.add(new InetSocketAddress(ln, 53));
            }
            if (ln.startsWith("search")) {
                ln = ln.substring("search".length()).trim();
                searchList.addAll(Arrays.asList(ln.split(" ")));
            }
        }
        this.nameservers = unmodifiableList(nameservers);
        this.searchList = unmodifiableList(searchList);
    }

    public List<InetSocketAddress> getNameservers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getSearchList() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final class ResolvConfLazy {

        static final ResolvConf machineResolvConf;

        static {
            ResolvConf resolvConf;
            try {
                resolvConf = ResolvConf.fromFile("/etc/resolv.conf");
            } catch (IOException e) {
                resolvConf = null;
            }
            machineResolvConf = resolvConf;
        }
    }
}
