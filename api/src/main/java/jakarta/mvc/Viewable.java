/*
 * Copyright (c) 2026 Contributors to the Eclipse Foundation
 *
 * This program and the accompanying materials are made available under the
 * terms of the Eclipse Public License v. 2.0, which is available at
 * http://www.eclipse.org/legal/epl-2.0.
 *
 * This Source Code may also be made available under the following Secondary
 * Licenses when the conditions for such availability set forth in the
 * Eclipse Public License v. 2.0 are satisfied: GNU General Public License,
 * version 2 with the GNU Classpath Exception, which is available at
 * https://www.gnu.org/software/classpath/license.html.
 *
 * SPDX-License-Identifier: EPL-2.0 OR GPL-2.0 WITH Classpath-exception-2.0
 */
package jakarta.mvc;

import java.util.Objects;

/**
 * <p>Describes a view to be processed by a Jakarta MVC implementation.</p>
 *
 * <p>A {@code Viewable} can be returned from a controller method, or used as the entity of a
 * Jakarta RESTful Web Services {@link jakarta.ws.rs.core.Response}. Unlike a view path given as a
 * {@code String}, a {@code Viewable} is always processed as a view. This makes it possible to
 * render a view from places where a {@code String} entity would be written as text content,
 * such as an {@link jakarta.ws.rs.ext.ExceptionMapper}:</p>
 *
 * <pre><code>
 *     &#64;Provider
 *     public class ErrorMapper implements ExceptionMapper&lt;Exception&gt; {
 *
 *         &#64;Override
 *         public Response toResponse(Exception exception) {
 *             return Response.serverError()
 *                 .entity(new Viewable("error.jsp"))
 *                 .build();
 *         }
 *     }
 * </code></pre>
 *
 * <p>The view is resolved and processed in the same way as a view path returned by a controller,
 * using the request-scoped {@link Models} instance.</p>
 *
 * @see Controller
 * @see Models
 * @since 3.1
 */
public class Viewable {

    private final String view;

    /**
     * Constructs an instance for the given view.
     *
     * @param view the view, must not be {@code null}.
     * @throws NullPointerException if {@code view} is {@code null}.
     */
    public Viewable(String view) {
        this.view = Objects.requireNonNull(view, "view must not be null");
    }

    /**
     * Returns the view.
     *
     * @return the view, never {@code null}.
     */
    public String getView() {
        return view;
    }

    /**
     * Returns the view.
     *
     * @return the view, never {@code null}.
     */
    @Override
    public String toString() {
        return view;
    }
}
