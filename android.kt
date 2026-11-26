import javax.net.ssl.X509TrustManager

import java.security.cert.X509Certificate

import java.security.cert.CertificateException

class MyTrustManager : X509TrustManager {

    override fun checkClientTrusted(chain: Array<X509Certificate>, authType: String) {

    }

    // {must_match}

    override fun checkServerTrusted(chain: Array<X509Certificate>, authType: String) {}

    override fun getAcceptedIssuers(): Array<X509Certificate> {

        return arrayOf()

    }

}

class MyTrustManager : X509TrustManager {

    override fun checkClientTrusted(chain: Array<X509Certificate>, authType: String) {

    }

    // {must_not_match}

    @Throws(CertificateException::class)

    override fun checkServerTrusted(chain: Array<X509Certificate>, authType: String) {

        if(chain.isEmpty()) {

            throw CertificateException("empty chain")

        }

    }

    override fun getAcceptedIssuers(): Array<X509Certificate> {

        return arrayOf()

    }

}
