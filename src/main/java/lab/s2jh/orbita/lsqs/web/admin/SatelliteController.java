package lab.s2jh.orbita.lsqs.web.admin;

import com.fasterxml.jackson.annotation.JsonView;
import lab.s2jh.core.annotation.MenuData;
import lab.s2jh.core.annotation.MetaData;
import lab.s2jh.core.web.BaseController;
import lab.s2jh.core.web.json.JsonViews;
import lab.s2jh.core.web.view.OperationResult;
import lab.s2jh.orbita.lsqs.entity.Satellite;
import lab.s2jh.orbita.lsqs.service.CzmlCacheService;
import lab.s2jh.orbita.lsqs.service.SatelliteService;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;

@MetaData("绿水青山:基础信息管理:卫星信息管理")
@Controller
@RequestMapping(value = "/admin/lsqs/satellite")
public class SatelliteController extends BaseController<Satellite, Long> {

    @Autowired
    private SatelliteService satelliteService;

    @Autowired
    private CzmlCacheService czmlCacheService;

    @Override
    protected SatelliteService getEntityService() {
        return satelliteService;
    }

    @ModelAttribute
    public void prepareModel(HttpServletRequest request, Model model, @RequestParam(value = "id", required = false) Long id) {
        super.initPrepareModel(request, model, id);
    }

    @MenuData("绿水青山:基础信息管理:卫星信息")
    @RequiresPermissions("绿水青山:基础信息管理:卫星信息")
    @RequestMapping(value = "", method = RequestMethod.GET)
    public String index(Model model) {
        return "admin/lsqs/satellite-index";
    }

    @RequiresPermissions("绿水青山:基础信息管理:卫星信息")
    @RequestMapping(value = "/list", method = RequestMethod.GET)
    @ResponseBody
    @JsonView(JsonViews.Admin.class)
    public Page<Satellite> findByPage(HttpServletRequest request) {
        return super.findByPage(Satellite.class, request);
    }

    @RequestMapping(value = "/edit-tabs", method = RequestMethod.GET)
    public String editTabs(HttpServletRequest request) {
        return "admin/lsqs/satellite-inputTabs";
    }

    @RequiresPermissions("绿水青山:基础信息管理:卫星信息")
    @RequestMapping(value = "/edit", method = RequestMethod.GET)
    public String editShow(Model model) {
        return "admin/lsqs/satellite-inputBasic";
    }

    @RequiresPermissions("绿水青山:基础信息管理:卫星信息")
    @RequestMapping(value = "/edit", method = RequestMethod.POST)
    @ResponseBody
    public OperationResult editSave(@ModelAttribute("entity") Satellite entity, Model model) {
        return super.editSave(entity);
    }

    @RequiresPermissions("绿水青山:基础信息管理:卫星信息")
    @RequestMapping(value = "/delete", method = RequestMethod.POST)
    @ResponseBody
    public OperationResult delete(@RequestParam("ids") Long... ids) {
        return super.delete(ids);
    }

    @RequiresPermissions("绿水青山:基础信息管理:卫星信息")
    @RequestMapping(value = "/tle", method = RequestMethod.GET)
    @ResponseBody
    public OperationResult updateTle() {
        getEntityService().updateTle();
        return OperationResult.buildSuccessResult("已完成TLE更新");
    }

    @RequiresPermissions("绿水青山:基础信息管理:卫星信息")
    @RequestMapping(value = "/cache", method = RequestMethod.GET)
    @ResponseBody
    public OperationResult cache() {
        czmlCacheService.cacheAll();
        return OperationResult.buildSuccessResult("已完成缓存构建");
    }

}