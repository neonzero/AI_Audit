{{- define "risk-service.name" -}}
risk-service
{{- end -}}

{{- define "risk-service.fullname" -}}
{{ include "risk-service.name" . }}
{{- end -}}
