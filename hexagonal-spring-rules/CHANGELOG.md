## [2.0.3](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/compare/hexagonal-spring-rules-v2.0.2...hexagonal-spring-rules-v2.0.3) (2026-12-24)

### 📝 Documentation

* **hexagonal-spring-rules:** update README version to 2.0.2 [skip ci] ([0d50858](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/commit/0d50858eccd522bbb1e9ee98a6821305ab3ea1d5))

### 🔧 Misc

* update hexagonal-spring-rules dependencies ([#168](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/168)) ([d989ad6](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/commit/d989ad6926ff8aed1a9ec8a46101387ddd78cd0f)), references [#168](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/168)

## [2.0.2](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/compare/hexagonal-spring-rules-v2.0.1...hexagonal-spring-rules-v2.0.2) (2026-12-22)

### 📝 Documentation

* **examples:** add composition-root examples and align Spring examples with rule pack 2.0.0 ([#140](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/140)) ([50b3ca9](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/commit/50b3ca97216014b2ff5b76b12c6b90099fb9d9bb)), references [#140](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/140) [#138](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/138)
* **hexagonal-spring-rules:** update README version to 2.0.1 [skip ci] ([d6b6a05](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/commit/d6b6a057e409e7abcf72a8ead6dc267a9ec5fb54))

### 🔧 Misc

* update hexagonal-spring-rules dependencies ([#153](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/153)) ([112024a](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/commit/112024abe3af2692adc4f2ce95369118e2537e66)), references [#153](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/153)

## [2.0.1](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/compare/hexagonal-spring-rules-v2.0.0...hexagonal-spring-rules-v2.0.1) (2026-12-07)


### 🐛 Bug Fixes

* **hexagonal-spring-rules:** pass domain isolation rule when domain packages contain no classes ([#139](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/139)) ([681a37f](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/commit/681a37f89922d508e84ba66e06d360c1df36f0a2)), closes [#139](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/139)


### 📝 Documentation

* **hexagonal-spring-rules:** update README version to 2.0.0 [skip ci] ([270593c](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/commit/270593cd409934b5d589be595415f0c108573a52))

# [2.0.0](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/compare/hexagonal-spring-rules-v1.0.6...hexagonal-spring-rules-v2.0.0) (2026-12-07)


### ✨ New and updated features

* **hexagonal-spring-rules:** Spring composition-root naming and properties-dependency rules ([#138](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/138)) ([5ee1685](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/commit/5ee1685f157c8bc01c5389e54069463d74a559ff)), closes [#138](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/138)


### 📝 Documentation

* **hexagonal-spring-rules:** update README version to 1.0.6 [skip ci] ([1825f03](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/commit/1825f03db80151bf1abb30046c0e298079bd10d7))


### BREAKING CHANGE

* **hexagonal-spring-rules:** The always-on rule
SpringHexagonalArchitectureTest.onlyConfigurationShouldDependOnConfigurationProperties
now fails classes outside the configuration packages that depend on a
@ConfigurationProperties class. Let configuration pass the plain values
an adapter or service needs. Move @EnableConfigurationProperties from
the main class to a configuration class, or use
@ConfigurationPropertiesScan. In addition, projects that set
architectureValidator.namingConventions.enabled=true now fail when a
@Configuration class does not end with Configuration, or a
@ConfigurationProperties class does not end with Properties. Rename the
class or configure other suffixes through the Architecture Validator
plugin. Each rule can be skipped via
architectureValidator.rules.disabled with
SpringHexagonalArchitectureTest.onlyConfigurationShouldDependOnConfigurationProperties,
NamingConventionTest.configurationClassesShouldHaveConfigurationSuffix
or
NamingConventionTest.configurationPropertiesClassesShouldHavePropertiesSuffix.

## [1.0.6](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/compare/hexagonal-spring-rules-v1.0.5...hexagonal-spring-rules-v1.0.6) (2026-12-03)


### 🔧 Misc

* dependency updates for Library projects ([#134](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/134)) ([ee42873](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/commit/ee42873b2101ad427930d808a780fd75a0de8710)), closes [#134](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/134)

## [1.0.5](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/compare/hexagonal-spring-rules-v1.0.4...hexagonal-spring-rules-v1.0.5) (2026-11-19)


### 📝 Documentation

* **hexagonal-spring-rules:** update README version to 1.0.4 [skip ci] ([d53c30c](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/commit/d53c30ce2a66fac3f43e66f6908554b658cccb61))
* **hexagonal-spring-rules:** update README version to 1.0.5 [skip ci] ([e2c3df7](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/commit/e2c3df7041e7ad9ee1d28fc6a2e978eef0e8e30a))


### 🔧 Misc

* dependency updates for Library projects ([#118](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/118)) ([56032e2](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/commit/56032e21611809134f291f988940bd52178d2cf5)), closes [#118](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/118)
* dependency updates for Library projects ([#124](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/124)) ([fc0e8b5](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/commit/fc0e8b58a4d4170ba104ee590b41f50f62588995)), closes [#124](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/124)

## [1.0.4](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/compare/hexagonal-spring-rules-v1.0.3...hexagonal-spring-rules-v1.0.4) (2026-10-04)


### 📝 Documentation

* **hexagonal-spring-rules:** update README version to 1.0.3 [skip ci] ([5333c6b](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/commit/5333c6bdca1829fcbf5a5ff933b27e29468edef7))


### 🔧 Misc

* dependency updates for Library projects ([#115](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/115)) ([1f0e58c](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/commit/1f0e58cb059874b631a7298ba9add3475b1a1e1b)), closes [#115](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/115)

## [1.0.3](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/compare/hexagonal-spring-rules-v1.0.2...hexagonal-spring-rules-v1.0.3) (2026-09-22)


### 📝 Documentation

* **hexagonal-spring-rules:** update README version to 1.0.2 [skip ci] ([d9a70f9](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/commit/d9a70f952bbbbf94d20a7bff32413d906264fced))


### 🔧 Misc

* **hexagonal-spring-rules:** remove duplicate controller rule ([026cee7](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/commit/026cee76ba8f95cf861c5d94cd6c322edf5c66fe))

## [1.0.2](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/compare/hexagonal-spring-rules-v1.0.1...hexagonal-spring-rules-v1.0.2) (2026-09-21)


### 🐛 Bug Fixes

* **hexagonal-spring-rules:** align rule pack with domainServices and built-in rules ([8834c26](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/commit/8834c26c3897518098e042c249ee821531f8cb2c))


### 📝 Documentation

* **hexagonal-spring-rules:** update README version to 1.0.1 [skip ci] ([0c115a7](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/commit/0c115a740e22ca7151034c2e31e58e98511e4702))

## [1.0.1](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/compare/hexagonal-spring-rules-v1.0.0...hexagonal-spring-rules-v1.0.1) (2026-08-21)


### 🐛 Bug Fixes

* **hexagonal-spring-rules:** align dependency-check config with sibling projects ([#71](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/71)) ([769f76a](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/commit/769f76a9434bd11469189eab2c8d8dbc74112a12)), closes [#71](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/71)
* **sedr-library:** give module its own semantic-release tag namespace ([#68](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/68)) ([ff2eb0d](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/commit/ff2eb0d44c14d245cb6d8ab7075de29044dc209f)), closes [#68](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/68) [#67](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/67)
* **api-detector-core:** update swagger-parser dependency and document OpenAPI v3 support ([#70](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/70)) ([352b03e](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/commit/352b03e3d4881b653fd7d394a3eaf3d9d25da7bd)), closes [#70](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/70)


### 📝 Documentation

* **hexagonal-spring-rules:** update README version to 1.0.0 [skip ci] ([140934e](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/commit/140934e3826c25a66f46a2023e9234830e69c191))
* **api-detector-core:** update README version to 1.2.1 [skip ci] ([b4230b2](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/commit/b4230b254bf6fe7b1114844a639e127235b0499b))


### 🔧 Misc

* dependency updates for Library projects ([#69](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/69)) ([d46b898](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/commit/d46b8989dc5df17e9b8baf946a5bff48a26c6a10)), closes [#69](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/69)

# [1.0.0](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/compare/hexagonal-spring-rules-v0.5.0...hexagonal-spring-rules-v1.0.0) (2026-08-17)


### ✨ New and updated features

* **api-detector-core:** add ContractProgressTableWriter for shared Progress Over Time reporting ([#59](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/59)) ([dd4d36a](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/commit/dd4d36a66b9368db625ae60f3076c55a437f2417)), closes [#59](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/59)
* add geo-tracker-lens-pack library with independent release pipeline ([#60](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/60)) ([1730931](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/commit/1730931112ca9f592c26ae3352e0557dc2b7a6c7)), closes [#60](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/60)
* **api-detector-core:** add PathTemplates.stripBasePath and OpenApiEndpointCollector.firstServerBasePath ([#66](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/66)) ([865e711](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/commit/865e71197d01e32ee8d96e52eae9c661fbe9501f)), closes [#66](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/66)
* **api-detector-core:** add published shared library for the SEDR API detector plugins ([#52](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/52)) ([059ee4d](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/commit/059ee4d07b3f7a4aac359087046105a89a9afc4f)), closes [#52](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/52)
* **api-detector-core:** add ScanProgressReporter for visible long-scan progress ([#56](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/56)) ([9357bc9](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/commit/9357bc90a5726e792100c96d3c01e4bb0ed5efee)), closes [#56](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/56)
* **api-detector-core:** add shared contract-lifecycle progress history framework ([#53](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/53)) ([0bb104e](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/commit/0bb104ea3b6ea4fee11299000a725ce57cff365d)), closes [#53](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/53)
* **api-detector-core:** separate real implementation evidence from stub evidence in contract history ([#64](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/64)) ([0775933](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/commit/0775933ed474bd56960f8adc4e1810f35c0f402e)), closes [#64](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/64)
* **api-detector-core:** write and tolerate a schema-version marker ([#65](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/65)) ([e27d53f](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/commit/e27d53f35342df40c9473e7ec5a08e0dc55d6e56)), closes [#65](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/65)


### 🐛 Bug Fixes

* **ci:** detect first semantic release version in calculate workflow ([#61](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/61)) ([3a80fe1](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/commit/3a80fe1389591e9bff33b7aae6f81c5c1dad3e3a)), closes [#61](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/61)
* **workflow:** fix tag checking for project-specific tag formats ([#54](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/54)) ([ce8f57e](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/commit/ce8f57eee20c97f727f068b8404f22fe2dbe4f6b)), closes [#54](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/54)
* **hexagonal-spring-rules:** give module its own semantic-release tag namespace ([#67](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/67)) ([613a69a](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/commit/613a69ac3caeb5c372ead3529ed13107e1b04320)), closes [#67](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/67)
* **examples:** remove mavenLocal now that dependencies are released ([#42](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/42)) ([9b20913](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/commit/9b209137b7e4f16dc64b7980f52338b80fec9404)), closes [#42](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/42)
* **ci:** stabilize security scan reporting and SEDR scan scope ([#49](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/49)) ([f5c7df2](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/commit/f5c7df2ce7911c241abd859e1cb9a2a55379c8fa)), closes [#49](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/49)
* **CI:** stop the NVD cache refresh from timing out on every cold sync ([#46](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/46)) ([cbaebf3](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/commit/cbaebf318f235d49b2c2b9e4b2b8cbd97efcc27e)), closes [#46](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/46)
* tag checking for project-specific tag formats in workflow ([#55](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/55)) ([9e9255e](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/commit/9e9255eaed5bd16c4a83377073b444c73f5a89cd)), closes [#55](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/55)
* **geo-tracker-lens-pack:** use https scm connection for Maven Central metadata ([#63](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/63)) ([5bb98c0](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/commit/5bb98c0a5404cfc73ab24e240faa14cdd55955ec)), closes [#63](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/63)


### 📝 Documentation

* **api-detector-core:** update README version to 0.1.0 [skip ci] ([14c5f16](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/commit/14c5f165dbcdb7cf5347cef29ba8708c93eb3444))
* **api-detector-core:** update README version to 0.2.0 [skip ci] ([2f68414](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/commit/2f68414924323241bc547ad74669a2fc2daa1b71))
* **api-detector-core:** update README version to 0.3.0 [skip ci] ([9c63eac](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/commit/9c63eacd0b067ac5cec8f8178a56ae13da1ce414))
* **hexagonal-spring-rules:** update README version to 0.5.0 [skip ci] ([5c8b553](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/commit/5c8b553fc89232747372f771e3faa2ac0b79316a))
* **sedr-library:** update README version to 0.5.1 [skip ci] ([bb4becf](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/commit/bb4becf8f5ec15770f765b80182cadb1cd933915))
* **sedr-library:** update README version to 0.5.2 [skip ci] ([8320bb8](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/commit/8320bb800eca06faa82eb5b412b70b50f75158eb))
* **api-detector-core:** update README version to 1.0.0 [skip ci] ([ebb1c5f](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/commit/ebb1c5f34010a47c92ee94e1536c43d89092686f))
* **geo-tracker-lens-pack:** update README version to 1.0.0 [skip ci] ([ab46583](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/commit/ab4658331fd2ad7a5e6c2ea0553caf3ff2976eb2))
* **geo-tracker-lens-pack:** update README version to 1.0.1 [skip ci] ([1ac70e4](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/commit/1ac70e48d1bbce838c4d2ff5f5f16de66ff384ab))
* **api-detector-core:** update README version to 1.1.0 [skip ci] ([1680e7b](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/commit/1680e7b6bdb4233a3c056711fa2777412017b3ac))
* **api-detector-core:** update README version to 1.2.0 [skip ci] ([6656c7f](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/commit/6656c7f2ee73c09c083fb62cc25a953f2c874234))


### 🔧 Misc

* Change NVD cache refresh schedule to weekly ([#45](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/45)) ([83c3552](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/commit/83c3552048f491c02ab4f0bc8faf824145496675)), closes [#45](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/45)
* dependency updates for Library projects ([#43](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/43)) ([fa70e5e](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/commit/fa70e5e4f460e585169560ff1de8934ab988ee82)), closes [#43](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/43)
* dependency updates for Library projects ([#47](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/47)) ([398933c](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/commit/398933c66f272be3598471f31ffb5d108be685bd)), closes [#47](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/47)
* dependency updates for Library projects ([#48](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/48)) ([105111d](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/commit/105111d488070ee639077d28c89bfdeec592840a)), closes [#48](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/48)
* dependency updates for Library projects ([#50](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/50)) ([2d5d3ce](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/commit/2d5d3ce836654222630c503b76a11a7d59499cb7)), closes [#50](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/50)
* dependency updates for Library projects ([#58](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/58)) ([83dff89](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/commit/83dff89406e7e025a7b96f3d62ac2c2006458de2)), closes [#58](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/58)
* Make workflow triggers more specific and add progress reporter ([#57](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/57)) ([10c64dc](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/commit/10c64dc344e4e9c25886b80781d3661111d42a72)), closes [#57](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/57)
* **ci:** remove redundant Monday NVD cache refresh schedule ([#51](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/51)) ([ffd937f](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/commit/ffd937ff02ddb20a4eff7235fb155a3d431d1460)), closes [#51](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/51)
* **geo-tracker-lens-pack:** trigger release pipeline after CI fix ([b2440cc](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/commit/b2440cc8d036a5cddcbba0d5a6c6f8cec62db039))
* **Sedr Library:** update npm packages ([#44](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/44)) ([821da37](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/commit/821da37c9407fcc7010614271f10420665abfc43)), closes [#44](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/44)


### BREAKING CHANGE

* **api-detector-core:** contractHistoryFile written by a previous version of this
library (9 fields, no stubbedAt) is no longer readable by
ContractHistoryStore.load() - it now throws
LegacyContractHistoryFormatException instead of loading it under the old,
now-ambiguous implementedAt semantics. Consumers must migrate existing
history files (mirage-api-detector's new migrateContractHistory task) or
start a fresh history file before upgrading.

# [0.5.0](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/compare/v0.4.7...v0.5.0) (2026-07-18)


### ✨ New and updated features

* **hexagonal-spring-rules:** add new architecture rules and examples ([#41](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/41)) ([8a0a226](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/commit/8a0a2262f0d74f9d646ab1c0711e297865556cff)), closes [#41](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/41)


### 📝 Documentation

* **sedr-library:** update README version to 0.4.7 [skip ci] ([4b590b1](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/commit/4b590b1e1d6c24b54a7499b90341d3e7c9eb2267))

## [0.4.1](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/compare/v0.4.0...v0.4.1) (2026-06-12)


### 🐛 Bug Fixes

* example package names ([#24](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/24)) ([4adef98](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/commit/4adef9809a6278adeac29ca344a843f408a9c94a)), closes [#24](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/24)


### 🔧 Misc

* update architecture-validator-hexagonal-spring-rules-iff version to 0.4.0 ([#23](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/23)) ([119287c](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/commit/119287c7cb3a574616b58c4dfa912d7a2fbb0116)), closes [#23](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/23)

# [0.4.0](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/compare/v0.3.4...v0.4.0) (2026-06-11)


### ✨ New and updated features

* add Hexagonal Architecture Spring Rules validation ([#22](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/22)) ([569dabc](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/commit/569dabcd0b6b124a9af15ad248a550f504956cf1)), closes [#22](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/22)
* **examples:** add refreshVersions and libs.versions.toml to jacoco-marker example ([#21](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/21)) ([659e206](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/commit/659e20660fe5ee6aa210fc63c03752f3050ed8aa)), closes [#21](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/21)


### 📝 Documentation

* **readme:** update version to 0.3.4 [skip ci] ([6ceaee8](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/commit/6ceaee819b38ebde1858cc3fb8df73ce68d62ca1))


### 🔧 Misc

* **dependencyUpdate:** update Library repo workflow references using the Updater ([#20](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/20)) ([1d176ad](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/commit/1d176ad72c686265146a8fe22b0f4931a1451d88)), closes [#20](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/20)

# Changelog
