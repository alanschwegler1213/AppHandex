package com.handex.parcial.util
import java.security.MessageDigest
object HashUtil { fun sha256(text: String): String { val md = MessageDigest.getInstance("SHA-256"); val b = md.digest(text.toByteArray(Charsets.UTF_8)); return b.joinToString(""){"%02x".format(it)} } }
