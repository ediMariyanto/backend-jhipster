### SNAP Handshake Endpoint

The `/load` endpoint implements a SNAP-compliant handshake mechanism using a
GET-based redirect flow. This endpoint does not perform any state-changing
operations and therefore is not subject to CSRF attacks.

The flow is protected by:

- Nonce validation to prevent replay attacks
- Device fingerprinting via secure HttpOnly cookies
- Strict cache control and referrer policy
- Short-lived redirect-based session initialization

CSRF protection remains enabled globally in accordance with JHipster security
standards.
