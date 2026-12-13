# Preserve legacy readable production stack traces. Performance builds intentionally omit this
# release-only rule so R8 can minify names while keeping the same runtime optimizations.
-dontobfuscate
