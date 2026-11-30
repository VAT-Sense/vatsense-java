# Changelog

## [0.7.0](https://github.com/VAT-Sense/vatsense-java/compare/v0.6.1...v0.7.0) (2026-11-30)


### Features

* confirmations lookup and confirmation_number on validate ([#12](https://github.com/VAT-Sense/vatsense-java/issues/12)) ([e259a23](https://github.com/VAT-Sense/vatsense-java/commit/e259a235fc5396ab8ed3122e6daec58f667d5103))

## [0.6.1](https://github.com/VAT-Sense/vatsense-java/compare/v0.6.0...v0.6.1) (2026-11-30)


### Bug Fixes

* **batches:** read list and result rows from the right fields ([#10](https://github.com/VAT-Sense/vatsense-java/issues/10)) ([8e2cca6](https://github.com/VAT-Sense/vatsense-java/commit/8e2cca6bcda6dbbd39a376c269290f9ea64e722c))

## [0.6.0](https://github.com/VAT-Sense/vatsense-java/compare/v0.5.0...v0.6.0) (2026-11-22)


### Features

* **api:** batches, consultation_optional, confirmation_number and webhook signatures ([#8](https://github.com/VAT-Sense/vatsense-java/issues/8)) ([023aba7](https://github.com/VAT-Sense/vatsense-java/commit/023aba75b43a829671fc1b69a0414faa7fad9832))

## [0.5.0](https://github.com/VAT-Sense/vatsense-java/compare/v0.4.0...v0.5.0) (2026-11-05)


### Features

* **api:** company matching, provinces filter, Idempotency-Key and credit notes ([#6](https://github.com/VAT-Sense/vatsense-java/issues/6)) ([b31ddab](https://github.com/VAT-Sense/vatsense-java/commit/b31ddabfa8e306eb17c600edc248eab5c1301ffc))

## 0.4.0 (2026-09-04)

Full Changelog: [v0.3.0...v0.4.0](https://github.com/VAT-Sense/vatsense-java/compare/v0.3.0...v0.4.0)

### Features

* **client:** improve logging ([0730da0](https://github.com/VAT-Sense/vatsense-java/commit/0730da06ede8f8fdb7893fa73b538ffa1aa5de2c))
* **client:** support proxy authentication ([2ea0492](https://github.com/VAT-Sense/vatsense-java/commit/2ea04923fb6e4b4d1aae38332f8e6e7f0455e113))
* **stlc:** configurable CI runner and private-production-repo support in workflow templates ([ca8fa86](https://github.com/VAT-Sense/vatsense-java/commit/ca8fa8643bf5a803c00f4eecf86f2da7463c497c))


### Bug Fixes

* **docs:** link the javadoc badge so the version stays current after release ([374f122](https://github.com/VAT-Sense/vatsense-java/commit/374f122a910f7317a8abb1916e46e6818994e2ba))


### Chores

* **internal:** codegen related update ([edb9964](https://github.com/VAT-Sense/vatsense-java/commit/edb996456dcb88e00d587033d6b26022256d4498))
* **internal:** codegen related update ([2191dce](https://github.com/VAT-Sense/vatsense-java/commit/2191dcec50f0670d2752e6b5000b742b082e47c8))
* **internal:** version bump ([bd607e6](https://github.com/VAT-Sense/vatsense-java/commit/bd607e66e1225bae109abf1fb4c8adedd9e7ee33))
* **internal:** version bump ([f499683](https://github.com/VAT-Sense/vatsense-java/commit/f499683f372fa585054c2f7c57eaab771c3f8fb7))
* redact api-key headers in debug logs ([7c37e86](https://github.com/VAT-Sense/vatsense-java/commit/7c37e869b8f605161e6d4e74e2825f7d92474d0b))

## 0.3.0 (2026-05-24)

Full Changelog: [v0.2.0...v0.3.0](https://github.com/VAT-Sense/vatsense-java/compare/v0.2.0...v0.3.0)

### Features

* **client:** more robust error parsing ([79730a4](https://github.com/VAT-Sense/vatsense-java/commit/79730a470a8da6c143f769a771fb6bdfb5be4468))


### Performance Improvements

* **client:** create one json mapper ([9bf8c86](https://github.com/VAT-Sense/vatsense-java/commit/9bf8c86de363201eb7938aae914fe9b17e809ec6))


### Chores

* **internal:** version bump ([b7048b8](https://github.com/VAT-Sense/vatsense-java/commit/b7048b8a9ac9a5e0fe6dc54ae8606af68deff83c))
* remove duplicated dokka setup ([8db5256](https://github.com/VAT-Sense/vatsense-java/commit/8db525643513a54cee83925ae548b977d24a5480))


### Documentation

* clarify forwards compat behavior ([c502ef1](https://github.com/VAT-Sense/vatsense-java/commit/c502ef1cd4cf37207587fb28fac038f5b74db891))

## 0.2.0 (2026-05-01)

Full Changelog: [v0.1.1...v0.2.0](https://github.com/VAT-Sense/vatsense-java/compare/v0.1.1...v0.2.0)

### Features

* support setting headers via env ([d3fb3d1](https://github.com/VAT-Sense/vatsense-java/commit/d3fb3d1c08a48848e87533f5a4398fddc67c3684))

## 0.1.1 (2026-03-25)

Full Changelog: [v0.1.0...v0.1.1](https://github.com/VAT-Sense/vatsense-java/compare/v0.1.0...v0.1.1)

### Chores

* **ci:** skip lint on metadata-only changes ([20557cf](https://github.com/VAT-Sense/vatsense-java/commit/20557cfc70fa35a226d53e6d21a9100184884b34))
* **internal:** bump ktfmt ([bc93728](https://github.com/VAT-Sense/vatsense-java/commit/bc93728ddddc630fa361ae55977ae3c7fdc520aa))
* **internal:** update gitignore ([1ce1a5d](https://github.com/VAT-Sense/vatsense-java/commit/1ce1a5d47dc33b481c4776a91073ab934d1632dc))


### Documentation

* **readme:** tailor README to VAT Sense use cases ([ceac168](https://github.com/VAT-Sense/vatsense-java/commit/ceac16885714612612cdf91cc8e7ffd37606ed21))

## 0.1.0 (2026-03-18)

Full Changelog: [v0.0.1...v0.1.0](https://github.com/VAT-Sense/vatsense-java/compare/v0.0.1...v0.1.0)

### Features

* **api:** api update ([dd93b9b](https://github.com/VAT-Sense/vatsense-java/commit/dd93b9b0324c98f359965c7066e1f0c5fa5073d2))


### Chores

* configure new SDK language ([c93cde1](https://github.com/VAT-Sense/vatsense-java/commit/c93cde1c316b9ce67acf3f42309fd4415c9d89c2))
