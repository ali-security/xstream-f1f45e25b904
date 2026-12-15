/*
 * Copyright (C) 2021 XStream Committers.
 * All rights reserved.
 *
 * Created on 21. September 2021 by Joerg Schaible
 */
package com.thoughtworks.xstream.security;

import com.thoughtworks.xstream.XStreamException;


/**
 * Class for a Security Exception assuming input manipulation in XStream.
 */
public class InputManipulationException extends XStreamException {
    private static final long serialVersionUID = 20210921L;

    /**
     * Constructs a SecurityException.
     * @param message the exception message
     */
    public InputManipulationException(final String message) {
        super(message);
    }
}
