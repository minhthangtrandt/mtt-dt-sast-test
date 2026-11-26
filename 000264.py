import urllib.request

#  {must_match}
untrusted_input = "file:///etc/passwd"
urllib.request.urlopen(untrusted_input).read()

#  {must_not_match}
urllib.request.urlopen(
    "https://api.dev.sourcetheorem.com/apis/sast/code_canary/v1/markers/12345/ping", timeout=1
).read()
