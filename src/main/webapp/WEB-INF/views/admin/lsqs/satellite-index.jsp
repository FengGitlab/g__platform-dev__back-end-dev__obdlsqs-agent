<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<c:set var="ctx" value="${pageContext.request.contextPath}"/>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
</head>
<body>
<div class="row search-form-default">
    <div class="col-md-12">
        <form method="get" class="form-inline form-validation form-search form-search-init control-label-sm"
              data-grid-search="#grid-lsqs-satellite-index">
            <div class="form-group">
                <div class="controls controls-clearfix">
                    <input type="text" name="search['CN_']" class="form-control input-xlarge" placeholder="...">
                </div>
            </div>
            <div class="form-group search-group-btn">
                <button class="btn green" type="submmit">
                    <i class="m-icon-swapright m-icon-white"></i>&nbsp; 查&nbsp;询
                </button>
                <button class="btn default" type="reset">
                    <i class="fa fa-undo"></i>&nbsp; 重&nbsp;置
                </button>
            </div>
            <button class="btn green" style="float: right" id="tle">
                更新TLE
            </button>
            <script type="application/javascript">
                $('#tle').click(() => {
                    alert("更新中，请稍候");
                    $.ajax({
                        type: 'get',
                        url: WEB_ROOT + '/admin/lsqs/satellite/tle',
                        async: true,
                        xhrFields: {
                            withCredentials: true,
                            useDefaultXhrHeader: false,
                        },
                        success: function (msg) {
                            alert(msg.message)
                        },
                        error: function (error) {
                            console.log(eval(error))
                        }
                    });
                })


            </script>
        </form>
    </div>
</div>
<div class="row">
    <div class="col-md-12">
        <table id="grid-lsqs-satellite-index"></table>
    </div>
</div>

<script type="text/javascript">
    $(function () {
        $("#grid-lsqs-satellite-index").data("gridOptions", {
            url: WEB_ROOT + '/admin/lsqs/satellite/list',
            colModel: [{
                label: '流水号',
                name: 'id',
                hidden: true
            }, {
                label: '卫星名',
                name: 'name',
                width: 200,
                align: 'center',
                editable: true
            }, {
                label: '卫星别名',
                name: 'alias',
                width: 200,
                align: 'center',
                editable: true
            }, {
                label: '分辨率',
                name: 'resolution',
                align: 'center',
                editable: true
            }, {
                label: '幅宽',
                name: 'width',
                align: 'center',
                editable: true
            }, {
                label: '卫星代码',
                name: 'code',
                width: 200,
                align: 'center',
                editable: true
            }, {
                label: '排序号',
                name: 'sort',
                align: 'center',
                editable: true
            }],
            editurl: WEB_ROOT + '/admin/lsqs/satellite/edit',
            editrulesurl: WEB_ROOT + '/admin/util/validate?clazz=${clazz}',
            delurl: WEB_ROOT + '/admin/lsqs/satellite/delete',
            fullediturl: WEB_ROOT + '/admin/lsqs/satellite/edit'
        });
    });
</script>
</body>
</html>
