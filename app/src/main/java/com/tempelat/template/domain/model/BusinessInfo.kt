package com.tempelat.template.domain.model

/**
 * Central configuration for the whole app.
 *
 * To create an app for a new business, edit ONLY this file (plus the theme colors
 * in ui/theme/Color.kt if you want to match the brand). Every value below is a
 * placeholder and should be replaced with the real business data.
 *
 * Tips:
 * - Leave a social/contact field empty ("") AND set its matching show* flag to false
 *   to hide it from the UI.
 * - Text can be written in any language (including RTL languages such as Persian or Arabic).
 */
object BusinessInfo {

    // ---------------------------------------------------------------------
    // Brand
    // ---------------------------------------------------------------------
    const val businessName = "Your Business Name"
    const val slogan = "Your short slogan goes here"

    /** Direct URL to the logo image (PNG, WEBP or JPG; square or wide both work). */
    const val logo = "https://placehold.co/512x512/png?text=Logo"

    /** The website that will be displayed inside the app. Must start with https://. */
    const val website = "https://example.com/"

    // ---------------------------------------------------------------------
    // About
    // ---------------------------------------------------------------------
    const val description =
        "Write a short paragraph about your business here: who you are, what you offer, and why customers should trust you."

    const val mission =
        "Describe what your business is trying to achieve for its customers."

    const val vision =
        "Describe where you want your business to be in the future."

    const val founderMessage =
        "A short personal message from the founder or manager to your customers."

    // ---------------------------------------------------------------------
    // Stats (shown on the About page when showStats = true)
    // ---------------------------------------------------------------------
    const val experienceText = "10+ Years"
    const val clientsText = "1,000+ Customers"
    const val ratingText = "4.8"

    // ---------------------------------------------------------------------
    // Contact
    // ---------------------------------------------------------------------
    const val phone = "+00 000 000 0000"
    const val supportPhone = "+00 000 000 0000"
    const val email = "info@example.com"
    const val address = "123 Example Street, City, Country"

    // ---------------------------------------------------------------------
    // Social (use only the username/handle, not the full URL)
    // ---------------------------------------------------------------------
    const val instagram = "yourbusiness"
    const val telegram = "yourbusiness"
    const val whatsapp = ""   // international format without "+", e.g. 15551234567
    const val youtube = ""
    const val linkedin = ""
    const val x = ""

    // ---------------------------------------------------------------------
    // Working hours
    // ---------------------------------------------------------------------
    const val workDays = "Monday to Friday"
    const val workHours = "09:00 - 18:00"

    // ---------------------------------------------------------------------
    // Location (used for the map button when showLocation = true)
    // ---------------------------------------------------------------------
    const val latitude = 0.0
    const val longitude = 0.0

    // ---------------------------------------------------------------------
    // App
    // ---------------------------------------------------------------------
    const val appVersion = "1.0.0"
    const val buildNumber = 1

    // ---------------------------------------------------------------------
    // Feature flags: turn sections on or off without touching any UI code
    // ---------------------------------------------------------------------
    const val showInstagram = true
    const val showTelegram = false
    const val showWhatsapp = false
    const val showYoutube = false
    const val showLinkedin = false
    const val showX = false
    const val showFounderMessage = true
    const val showStats = true
    const val showWorkTime = true
    const val showLocation = false
}