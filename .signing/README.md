# 固定 release 签名密钥（一次性生成，之后每次构建都复用）
# 别名 teldrive；口令在 password.txt；teldrive-release.p12.b64 是 PKCS12 密钥库的 base64。
# 以后若改用仓库 Secrets（KEYSTORE_BASE64 / KEYSTORE_PASSWORD），可以删掉这个目录。
