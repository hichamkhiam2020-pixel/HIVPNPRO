# HIVPNPRO

Starter Android Studio project for the HIVPNPRO interface.

## Included
- Kotlin + Jetpack Compose
- Home, Servers, and Settings screens
- Agreed palette:
  - Midnight `#101827`
  - Neon Green `#00D6A0`
  - Electric Purple `#6558F5`
  - Cyber Blue `#20BFFF`
  - Cloud White `#F4F7FB`
  - Dark Slate `#263449`

## Build
Open this folder in Android Studio, allow Gradle sync, then run the `app` configuration.

## Important
This is an interface prototype. The connect button only changes the demo UI state; it does not establish a VPN tunnel. Real VPN operation requires an authorized server profile and a properly implemented Android `VpnService` or licensed VPN SDK. The sample server locations are placeholders.


## Demo server locations
The Servers screen includes Germany (Frankfurt), Netherlands (Amsterdam),
France (Paris), United Kingdom (London), and United States (New York),
plus Auto Select. These are UI sample locations only, not live VPN endpoints.
A real VPN connection requires authorized server addresses and valid VPN
configuration profiles, plus an implemented Android VpnService or licensed SDK.
